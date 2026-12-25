package ctn.stonecraft.common.block;

import com.mojang.serialization.MapCodec;
import ctn.stonecraft.init.ScBlockEntities;
import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.CompoundContainer;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoubleBlockCombiner;
import net.minecraft.world.level.block.DoubleBlockCombiner.BlockType;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiPredicate;

public class ScStoneChestBlock extends AbstractChestBlock<ScStoneChestBlockEntity> implements SimpleWaterloggedBlock {
	public static final MapCodec<ScStoneChestBlock> CODEC = simpleCodec(ScStoneChestBlock::new);
	public static final DirectionProperty FACING;
	public static final EnumProperty<ChestType> TYPE;
	public static final BooleanProperty WATERLOGGED;
	public static final int EVENT_SET_OPEN_COUNT = 1;
	protected static final int AABB_OFFSET = 1;
	protected static final int AABB_HEIGHT = 14;
	protected static final VoxelShape NORTH_AABB;
	protected static final VoxelShape SOUTH_AABB;
	protected static final VoxelShape WEST_AABB;
	protected static final VoxelShape EAST_AABB;
	protected static final VoxelShape AABB;
	private static final DoubleBlockCombiner.Combiner<ChestBlockEntity, Optional<Container>> CHEST_COMBINER;
	private static final DoubleBlockCombiner.Combiner<ChestBlockEntity, Optional<MenuProvider>> MENU_PROVIDER_COMBINER;

	public ScStoneChestBlock(BlockBehaviour.Properties properties) {
		super(properties, ScBlockEntities.COMPRESSED_STONE_CHEST);
		this.registerDefaultState(this.stateDefinition.any()
				.setValue(FACING, Direction.NORTH)
				.setValue(TYPE, ChestType.SINGLE)
				.setValue(WATERLOGGED, false));
	}

	@Override
	public MapCodec<? extends AbstractChestBlock<ScStoneChestBlockEntity>> codec() {
		return CODEC;
	}

	public static DoubleBlockCombiner.BlockType getBlockType(BlockState state) {
		ChestType chesttype = state.getValue(TYPE);
		if (chesttype == ChestType.SINGLE) {
			return BlockType.SINGLE;
		}
		return chesttype == ChestType.RIGHT ? BlockType.FIRST : BlockType.SECOND;
	}

	@Override
	protected RenderShape getRenderShape(BlockState state) {
		return RenderShape.ENTITYBLOCK_ANIMATED;
	}

	@Override
	protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level,
	                                  BlockPos currentPos, BlockPos facingPos) {
		if (state.getValue(WATERLOGGED)) {
			level.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		}

		if (facingState.is(this) && facing.getAxis().isHorizontal()) {
			ChestType chesttype = facingState.getValue(TYPE);
			if (state.getValue(TYPE) == ChestType.SINGLE && chesttype != ChestType.SINGLE
					&& state.getValue(FACING) == facingState.getValue(FACING)
					&& getConnectedDirection(facingState) == facing.getOpposite()) {
				return state.setValue(TYPE, chesttype.getOpposite());
			}
		} else if (getConnectedDirection(state) == facing) {
			return state.setValue(TYPE, ChestType.SINGLE);
		}

		return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		if (state.getValue(TYPE) == ChestType.SINGLE) {
			return AABB;
		}
		return switch (getConnectedDirection(state)) {
			case SOUTH -> SOUTH_AABB;
			case WEST -> WEST_AABB;
			case EAST -> EAST_AABB;
			default -> NORTH_AABB;
		};
	}

	public static Direction getConnectedDirection(BlockState state) {
		Direction direction = state.getValue(FACING);
		return state.getValue(TYPE) == ChestType.LEFT ? direction.getClockWise() : direction.getCounterClockWise();
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		ChestType chesttype = ChestType.SINGLE;
		Direction direction = context.getHorizontalDirection().getOpposite();
		FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());
		boolean flag = context.isSecondaryUseActive();
		Direction direction1 = context.getClickedFace();
		if (direction1.getAxis().isHorizontal() && flag) {
			Direction direction2 = this.candidatePartnerFacing(context, direction1.getOpposite());
			if (direction2 != null && direction2.getAxis() != direction1.getAxis()) {
				direction = direction2;
				chesttype = direction2.getCounterClockWise() == direction1.getOpposite() ? ChestType.RIGHT : ChestType.LEFT;
			}
		}

		if (chesttype == ChestType.SINGLE && !flag) {
			if (direction == this.candidatePartnerFacing(context, direction.getClockWise())) {
				chesttype = ChestType.LEFT;
			} else if (direction == this.candidatePartnerFacing(context, direction.getCounterClockWise())) {
				chesttype = ChestType.RIGHT;
			}
		}

		return this.defaultBlockState()
				.setValue(FACING, direction)
				.setValue(TYPE, chesttype)
				.setValue(WATERLOGGED, fluidstate.getType() == Fluids.WATER);
	}

	@Override
	protected FluidState getFluidState(BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}

	@Nullable
	private Direction candidatePartnerFacing(BlockPlaceContext context, Direction direction) {
		BlockState blockstate = context.getLevel().getBlockState(context.getClickedPos().relative(direction));
		return blockstate.is(this) && blockstate.getValue(TYPE) == ChestType.SINGLE ? blockstate.getValue(FACING) : null;
	}

	@Override
	protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
		Containers.dropContentsOnDestroy(state, newState, level, pos);
		super.onRemove(state, level, pos, newState, isMoving);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		if (level.isClientSide) {
			return InteractionResult.SUCCESS;
		}
		MenuProvider menuprovider = this.getMenuProvider(state, level, pos);
		if (menuprovider != null) {
			player.openMenu(menuprovider);
			player.awardStat(this.getOpenChestStat());
			PiglinAi.angerNearbyPiglins(player, true);
		}
		return InteractionResult.CONSUME;
	}

	protected Stat<ResourceLocation> getOpenChestStat() {
		return Stats.CUSTOM.get(Stats.OPEN_CHEST);
	}

	public BlockEntityType<? extends ScStoneChestBlockEntity> blockEntityType() {
		return this.blockEntityType.get();
	}

	@Nullable
	public static Container getContainer(ScStoneChestBlock chest, BlockState state, Level level, BlockPos pos, boolean override) {
		return chest.combine(state, level, pos, override).apply(CHEST_COMBINER).orElse(null);
	}

	@Override
	public DoubleBlockCombiner.NeighborCombineResult<? extends ChestBlockEntity> combine(BlockState state, Level level, BlockPos pos, boolean override) {
		BiPredicate<LevelAccessor, BlockPos> bipredicate;
		if (override) {
			bipredicate = (pLevel, pPos) -> false;
		} else {
			bipredicate = ScStoneChestBlock::isChestBlockedAt;
		}
		return DoubleBlockCombiner.combineWithNeigbour(
				this.blockEntityType.get(),
				ScStoneChestBlock::getBlockType,
				ScStoneChestBlock::getConnectedDirection,
				FACING,
				state,
				level,
				pos,
				bipredicate);
	}

	@Nullable
	@Override
	protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
		return this.combine(state, level, pos, false).apply(MENU_PROVIDER_COMBINER).orElse(null);
	}

	public static DoubleBlockCombiner.Combiner<ChestBlockEntity, Float2FloatFunction> opennessCombiner(final LidBlockEntity lid) {
		return new DoubleBlockCombiner.Combiner<>() {
			@Override
			public Float2FloatFunction acceptDouble(ChestBlockEntity first, ChestBlockEntity second) {
				return partialTick -> Math.max(first.getOpenNess(partialTick), second.getOpenNess(partialTick));
			}

			@Override
			public Float2FloatFunction acceptSingle(ChestBlockEntity single) {
				return single::getOpenNess;
			}

			@Override
			public Float2FloatFunction acceptNone() {
				return lid::getOpenNess;
			}
		};
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new ScStoneChestBlockEntity(pos, state);
	}

	@Nullable
	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
		return level.isClientSide
				? createTickerHelper(blockEntityType, this.blockEntityType(), ChestBlockEntity::lidAnimateTick)
				: null;
	}

	public static boolean isChestBlockedAt(LevelAccessor level, BlockPos pos) {
		return isBlockedChestByBlock(level, pos) || isCatSittingOnChest(level, pos);
	}

	private static boolean isBlockedChestByBlock(BlockGetter level, BlockPos pos) {
		BlockPos blockpos = pos.above();
		return level.getBlockState(blockpos).isRedstoneConductor(level, blockpos);
	}

	private static boolean isCatSittingOnChest(LevelAccessor level, BlockPos pos) {
		List<Cat> list = level.getEntitiesOfClass(Cat.class, new AABB(
				pos.getX(), pos.getY() + 1, pos.getZ(),
				pos.getX() + 1, pos.getY() + 2, pos.getZ() + 1));
		if (!list.isEmpty()) {
			for (Cat cat : list) {
				if (cat.isInSittingPose()) {
					return true;
				}
			}
		}
		return false;
	}

	@Override
	protected boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState blockState, Level level, BlockPos pos) {
		return AbstractContainerMenu.getRedstoneSignalFromContainer(getContainer(this, blockState, level, pos, false));
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror) {
		BlockState rotated = state.rotate(mirror.getRotation(state.getValue(FACING)));
		return mirror == Mirror.NONE ? rotated : rotated.setValue(TYPE, rotated.getValue(TYPE).getOpposite());
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, TYPE, WATERLOGGED);
	}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType) {
		return false;
	}

	@Override
	protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		BlockEntity blockentity = level.getBlockEntity(pos);
		if (blockentity instanceof ChestBlockEntity chest) {
			chest.recheckOpen();
		}
	}

	static {
		FACING = BlockStateProperties.HORIZONTAL_FACING;
		TYPE = BlockStateProperties.CHEST_TYPE;
		WATERLOGGED = BlockStateProperties.WATERLOGGED;
		NORTH_AABB = Block.box(1.0, 0.0, 0.0, 15.0, 14.0, 15.0);
		SOUTH_AABB = Block.box(1.0, 0.0, 1.0, 15.0, 14.0, 16.0);
		WEST_AABB = Block.box(0.0, 0.0, 1.0, 15.0, 14.0, 15.0);
		EAST_AABB = Block.box(1.0, 0.0, 1.0, 16.0, 14.0, 15.0);
		AABB = Block.box(1.0, 0.0, 1.0, 15.0, 14.0, 15.0);
		CHEST_COMBINER = new DoubleBlockCombiner.Combiner<>() {
			@Override
			public Optional<Container> acceptDouble(ChestBlockEntity first, ChestBlockEntity second) {
				return Optional.of(new CompoundContainer(first, second));
			}

			@Override
			public Optional<Container> acceptSingle(ChestBlockEntity single) {
				return Optional.of(single);
			}

			@Override
			public Optional<Container> acceptNone() {
				return Optional.empty();
			}
		};
		MENU_PROVIDER_COMBINER = new DoubleBlockCombiner.Combiner<>() {
			@Override
			public Optional<MenuProvider> acceptDouble(final ChestBlockEntity firstEntity, final ChestBlockEntity secondEntity) {
				final ScStoneChestBlockEntity first = (ScStoneChestBlockEntity) firstEntity;
				final ScStoneChestBlockEntity second = (ScStoneChestBlockEntity) secondEntity;
				final Container container = new CompoundContainer(first, second);
				return Optional.of(new MenuProvider() {
					@Nullable
					@Override
					public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
						if (first.canOpen(player) && second.canOpen(player)) {
							first.unpackLootTable(player);
							second.unpackLootTable(player);
							return ChestMenu.sixRows(containerId, inventory, container);
						}
						return null;
					}

					@Override
					public Component getDisplayName() {
						if (first.hasCustomName()) {
							return first.getDisplayName();
						}
						return second.hasCustomName() ? second.getDisplayName() : Component.translatable("container.chestDouble");
					}
				});
			}

			@Override
			public Optional<MenuProvider> acceptSingle(ChestBlockEntity single) {
				return Optional.of(single);
			}

			@Override
			public Optional<MenuProvider> acceptNone() {
				return Optional.empty();
			}
		};
	}
}
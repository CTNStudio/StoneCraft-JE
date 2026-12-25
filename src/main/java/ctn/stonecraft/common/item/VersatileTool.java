package ctn.stonecraft.common.item;

import com.mojang.datafixers.util.Pair;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static ctn.stonecraft.datagen.ScTags.ScBlocks.MINEABLE_WITH_VERSATILE;
import static net.minecraft.world.item.HoeItem.changeIntoState;
import static net.neoforged.neoforge.common.ItemAbilities.*;

public class VersatileTool extends DiggerItem {
	public VersatileTool(Tier tier, Properties properties) {
		super(tier, MINEABLE_WITH_VERSATILE, properties);
	}

	@Override
	public @NotNull DataComponentMap components() {
		return super.components();
	}

	@Override
	public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
		Level level = context.getLevel();
		BlockPos blockpos = context.getClickedPos();
		Player player = context.getPlayer();

		block:
		{
			axe:
			{
				if (playerHasShieldUseIntent(context)) {
					break block;
				}

				Optional<BlockState> optional = this.evaluateNewBlockState(level, blockpos, player, level.getBlockState(blockpos), context);
				if (optional.isEmpty()) {
					break axe;
				}
				ItemStack itemstack = context.getItemInHand();
				if (player instanceof ServerPlayer) {
					CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger((ServerPlayer) player, blockpos, itemstack);
				}

				level.setBlock(blockpos, optional.get(), 11);
				level.gameEvent(GameEvent.BLOCK_CHANGE, blockpos, GameEvent.Context.of(player, optional.get()));
				if (player != null) {
					itemstack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(context.getHand()));
				}

				return InteractionResult.sidedSuccess(level.isClientSide);
			}

			hoe:
			{
				BlockState toolModifiedState = level.getBlockState(blockpos).getToolModifiedState(context, net.neoforged.neoforge.common.ItemAbilities.HOE_TILL, false);
				if (toolModifiedState == null) {
					break hoe;
				}

				Pair<Predicate<UseOnContext>, Consumer<UseOnContext>> pair = Pair.of(ctx -> true, changeIntoState(toolModifiedState));
				Predicate<UseOnContext> predicate = pair.getFirst();
				Consumer<UseOnContext> consumer = pair.getSecond();

				if (!predicate.test(context)) {
					break hoe;
				}

				Player player2 = context.getPlayer();
				level.playSound(player2, blockpos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0F, 1.0F);

				if (!level.isClientSide) {
					consumer.accept(context);
					if (player2 != null) {
						context.getItemInHand().hurtAndBreak(1, player2, LivingEntity.getSlotForHand(context.getHand()));
					}
				}

				return InteractionResult.sidedSuccess(level.isClientSide);
			}
		}

		return InteractionResult.PASS;
	}

	private static boolean playerHasShieldUseIntent(UseOnContext context) {
		Player player = context.getPlayer();
		return context.getHand().equals(InteractionHand.MAIN_HAND) && player.getOffhandItem().is(Items.SHIELD) && !player.isSecondaryUseActive();
	}

	private Optional<BlockState> evaluateNewBlockState(Level level, BlockPos pos, @Nullable Player player, BlockState state, UseOnContext context) {
		Optional<BlockState> optional = Optional.ofNullable(state.getToolModifiedState(context, ItemAbilities.AXE_STRIP, false));
		if (optional.isPresent()) {
			level.playSound(player, pos, SoundEvents.AXE_STRIP, SoundSource.BLOCKS, 1.0F, 1.0F);
			return optional;
		}
		Optional<BlockState> optional1 = Optional.ofNullable(state.getToolModifiedState(context, ItemAbilities.AXE_SCRAPE, false));
		if (optional1.isPresent()) {
			level.playSound(player, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS, 1.0F, 1.0F);
			level.levelEvent(player, 3005, pos, 0);
			return optional1;
		}
		Optional<BlockState> optional2 = Optional.ofNullable(state.getToolModifiedState(context, ItemAbilities.AXE_WAX_OFF, false));
		if (optional2.isPresent()) {
			level.playSound(player, pos, SoundEvents.AXE_WAX_OFF, SoundSource.BLOCKS, 1.0F, 1.0F);
			level.levelEvent(player, 3004, pos, 0);
			return optional2;
		}
		return Optional.empty();
	}

	@Override
	public boolean canPerformAction(@NotNull ItemStack stack, net.neoforged.neoforge.common.@NotNull ItemAbility itemAbility) {
		return Stream.of(DEFAULT_AXE_ACTIONS, DEFAULT_PICKAXE_ACTIONS, DEFAULT_SHOVEL_ACTIONS, DEFAULT_HOE_ACTIONS).anyMatch(itemAbilities -> itemAbilities.contains(itemAbility));
	}
}
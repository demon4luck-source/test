package dev.fernandfable.block;

import dev.fernandfable.world.Season;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** A pocket calendar that reports the current in-game season. */
public class SeasonCalendarItem extends Item {
    public SeasonCalendarItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            Season season = Season.at(level);
            player.displayClientMessage(Component.translatable(
                "message.fernandfable.season",
                Component.translatable("season.fernandfable." + season.name().toLowerCase()),
                Season.dayOfSeason(level), Season.year(level)
            ), true);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}

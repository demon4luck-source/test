package dev.fernandfable.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

/** Seed that plants its matching crop on farmland. */
public class FFSeedItem extends Item {
    private final CropBlock crop;
    public FFSeedItem(CropBlock crop, Properties properties) { super(properties); this.crop = crop; }
    @Override public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos target = context.getClickedPos().relative(context.getClickedFace());
        if (context.getClickedFace() != net.minecraft.core.Direction.UP || !level.getBlockState(context.getClickedPos()).is(Blocks.FARMLAND)) return InteractionResult.PASS;
        if (!level.isEmptyBlock(target) || !crop.defaultBlockState().canSurvive(level, target)) return InteractionResult.PASS;
        if (!level.isClientSide) {
            level.setBlock(target, crop.defaultBlockState(), 3);
            if (!context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}

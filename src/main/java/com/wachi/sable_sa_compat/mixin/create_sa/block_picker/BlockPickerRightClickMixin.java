package com.wachi.sable_sa_compat.mixin.create_sa.block_picker;

import com.wachi.sable_sa_compat.SableSaCompat;
import net.furtitwo.createstuffadditions.logic.gadget.BlockPicker;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BlockPicker.class)
public class BlockPickerRightClickMixin {

    /// Create SA only stores the block state of the lifted block, so any block entity data would be lost
    @Redirect(
            method = "onUseOnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isEmptyBlock(Lnet/minecraft/core/BlockPos;)Z",
            ordinal = 0), remap = false
    )
    private static boolean checkBlockEntity(Level instance, BlockPos blockPos){
        return instance.isEmptyBlock(blockPos)
                || (!SableSaCompat.allowBlockEntityPicking && instance.getBlockEntity(blockPos) != null);
    }
}

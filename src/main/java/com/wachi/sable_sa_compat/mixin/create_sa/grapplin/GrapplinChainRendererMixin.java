package com.wachi.sable_sa_compat.mixin.create_sa.grapplin;

import com.wachi.sable_sa_compat.SableSaCompat;
import net.furtitwo.createstuffadditions.client.GrapplinChainRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GrapplinChainRenderer.class)
public abstract class GrapplinChainRendererMixin {

    /// When the hooked sublevel is not loaded on this client, the hook can't be projected to the world and stays at
    /// its plot coordinates, millions of blocks away. Create SA renders 2 chain links per block of distance without any
    /// limit, so that would freeze/crash the game. In that case we don't render the chain at all.
    @ModifyArg(
            method = "renderChain",
            at = @At(value = "INVOKE", target = "Ljava/lang/Math;ceil(D)D"), remap = false
    )
    private static double limitChainLength(double distance){
        return distance > SableSaCompat.MAX_CHAIN_RENDER_DISTANCE ? 0 : distance;
    }
}

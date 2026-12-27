package com.wachi.sable_sa_compat.mixin.create_sa.client;

import com.wachi.sable_sa_compat.SableSaCompat;
import net.furtitwo.createstuffadditions.events.ClientEvents;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// Since 2.1.5a, Create SA draws every exoskeleton/jetpack first person arm from this single event handler
@Mixin(ClientEvents.class)
public class HideFirstPersonArmorMixin {

    @Inject(method = "onRenderArm", at = @At(value = "HEAD"), remap = false, cancellable = true)
    private static void hideFirstPersonArmor(RenderArmEvent event, CallbackInfo ci){
        if(SableSaCompat.hideFpArmorHand) ci.cancel();
    }
}

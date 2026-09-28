package com.wachi.sable_sa_compat.client.fp;

import com.wachi.sable_sa_compat.SableSaCompat;
import net.mcreator.createstuffadditions.client.model.Modelandesite_exoskeleton;
import net.mcreator.createstuffadditions.init.CreateSaModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderArmEvent;

@EventBusSubscriber({Dist.CLIENT})
public class NetheriteExoskeletonFirstPersonRenderer {
    private static final ResourceLocation NETHERITE_ARMOR_LOCATION = ResourceLocation.fromNamespaceAndPath(
            SableSaCompat.MODID,
            "textures/entities/netherite_diving_arm2.png"
    );

    private static boolean isRendererActive(){
        var mc = Minecraft.getInstance();
        return !SableSaCompat.hideFpArmorHand
                && SableSaCompat.showNetheriteExoskeletonFirstPersonArmor
                && mc.player != null && CreateSaModItems.NETHERITE_EXOSKELETON_CHESTPLATE.get() == mc.player.getItemBySlot(EquipmentSlot.CHEST).getItem();
    }

    @SubscribeEvent(
            priority = EventPriority.LOWEST
    )
    public static void onRenderPlayerHand(RenderArmEvent event) {
        if (isRendererActive()) {
            Minecraft mc = Minecraft.getInstance();
            LocalPlayer player = mc.player;
            MultiBufferSource buffer = event.getMultiBufferSource();
            EntityRenderer var5 = mc.getEntityRenderDispatcher().getRenderer(player);
            if (var5 instanceof PlayerRenderer) {
                PlayerRenderer pr = (PlayerRenderer)var5;
                Modelandesite_exoskeleton var7 = new Modelandesite_exoskeleton(Minecraft.getInstance().getEntityModels().bakeLayer(Modelandesite_exoskeleton.LAYER_LOCATION));
                ((PlayerModel)pr.getModel()).copyPropertiesTo(var7);
                var7.setupAnim(player, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
                ModelPart armPart = event.getArm() == HumanoidArm.LEFT ? var7.leftArm : var7.rightArm;
                armPart.xRot = 0.0F;
                armPart.render(event.getPoseStack(), buffer.getBuffer(RenderType.entityCutoutNoCull(NETHERITE_ARMOR_LOCATION)), event.getPackedLight(), OverlayTexture.NO_OVERLAY);
                event.setCanceled(true);
            }
        }
    }
}

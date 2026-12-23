package com.skd.infotab.mixin;

import com.skd.infotab.AfkNameTagHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {

    @Inject(method = "getNameTag", at = @At("RETURN"), cancellable = true)
    private void infotab$afkNameTag(Entity entity, CallbackInfoReturnable<Component> cir) {
        Component decorated = AfkNameTagHandler.getAfkNameTag(entity, cir.getReturnValue());
        if (decorated != null) {
            cir.setReturnValue(decorated);
        }
    }
}

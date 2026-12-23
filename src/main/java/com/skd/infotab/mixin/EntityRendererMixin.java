package com.skd.infotab.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.infotab.AfkNameTagHandler;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Prefixes AFK players' name tags with [AFK]. Vanilla 1.21.1 has no {@code getNameTag}; the name is
 * handed to {@code renderNameTag}, so this cancels the original call and re-runs it with the
 * decorated name. The recursive call no longer matches the AFK prefix, so it only renders once.
 */
@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {

	@Invoker("renderNameTag")
	protected abstract void infotab$renderNameTag(Entity entity, Component displayName, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, float partialTick);

	@Inject(
			method = "renderNameTag(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V",
			at = @At("HEAD"), cancellable = true)
	private void infotab$afkNameTag(Entity entity, Component displayName, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, float partialTick, CallbackInfo ci) {
		Component decorated = AfkNameTagHandler.getAfkNameTag(entity, displayName);
		if (decorated != null) {
			this.infotab$renderNameTag(entity, decorated, poseStack, bufferSource, packedLight, partialTick);
			ci.cancel();
		}
	}
}

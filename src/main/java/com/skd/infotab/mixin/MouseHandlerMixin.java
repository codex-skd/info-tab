package com.skd.infotab.mixin;

import com.skd.infotab.AfkActivityClientHandler;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {

	@Inject(method = "onPress(JIII)V", at = @At("HEAD"))
	private void infotab$onMouseButton(long window, int button, int action, int mods, CallbackInfo ci) {
		if (action == 1) {
			AfkActivityClientHandler.onInput();
		}
	}
}

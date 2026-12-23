package com.skd.infotab.mixin;

import com.skd.infotab.AfkActivityClientHandler;
import net.minecraft.client.KeyboardHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {

	@Inject(method = "keyPress(JIIII)V", at = @At("HEAD"))
	private void infotab$onKeyPress(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
		if (action == 1) {
			AfkActivityClientHandler.onInput();
		}
	}
}

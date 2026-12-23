package com.skd.infotab.mixin;

import com.skd.infotab.AfkActivityClientHandler;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {

    @Inject(method = "onButton", at = @At("HEAD"))
    private void infotab$onMouseButton(long window, MouseButtonInfo button, int action, CallbackInfo ci) {
        if (action == 1) {
            AfkActivityClientHandler.onInput();
        }
    }
}

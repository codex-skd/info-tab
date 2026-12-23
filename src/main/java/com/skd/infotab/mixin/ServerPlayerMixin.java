package com.skd.infotab.mixin;

import com.skd.infotab.InfoTab;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Supplies the tab list name (dimension tag and [AFK] prefix) built by the mod, since the vanilla
 * implementation returns {@code null} and lets the client fall back to the player name.
 */
@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {

    @Inject(method = "getTabListDisplayName", at = @At("HEAD"), cancellable = true)
    private void infotab$tabListDisplayName(CallbackInfoReturnable<Component> cir) {
        cir.setReturnValue(InfoTab.makeTabListName((ServerPlayer) (Object) this));
    }
}

package com.queen.visuals.mixin;

import com.queen.visuals.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void queen$esp(CallbackInfoReturnable<Boolean> cir) {
        if (Modules.esp && (Object) this instanceof PlayerEntity p
            && p != MinecraftClient.getInstance().player) {
            cir.setReturnValue(true);
        }
    }
}

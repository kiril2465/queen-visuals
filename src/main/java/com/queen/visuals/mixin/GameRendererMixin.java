package com.queen.visuals.mixin;

import com.queen.visuals.Modules;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void queen$zoom(CallbackInfoReturnable<Float> cir) {
        if (Modules.zoom) cir.setReturnValue(cir.getReturnValue() / 4f);
    }
}

package com.queen.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class QueenVisuals implements ClientModInitializer {
    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category cat = KeyBinding.Category.create(Identifier.of("queenvisuals", "main"));
        menuKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key.queenvisuals.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, cat));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new MenuScreen());
            }
            if (client.player == null) return;
            if (Modules.fullBright) {
                client.player.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
            } else if (client.player.hasStatusEffect(StatusEffects.NIGHT_VISION)) {
                StatusEffectInstance e = client.player.getStatusEffect(StatusEffects.NIGHT_VISION);
                if (e != null && e.getDuration() <= 400) client.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
            }
        });

        HudRenderCallback.EVENT.register((ctx, tick) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.options.hudHidden) return;
            ctx.drawTextWithShadow(mc.textRenderer, "Queen Visuals", 4, 4, 0xFFFF55CC);
            if (!Modules.arrayList) return;
            List<String> on = new ArrayList<>();
            if (Modules.fullBright) on.add("FullBright");
            if (Modules.esp) on.add("ESP");
            if (Modules.zoom) on.add("Zoom");
            on.sort((a, b) -> mc.textRenderer.getWidth(b) - mc.textRenderer.getWidth(a));
            int w = mc.getWindow().getScaledWidth(), y = 4;
            for (String s : on) {
                ctx.drawTextWithShadow(mc.textRenderer, s, w - mc.textRenderer.getWidth(s) - 4, y, 0xFFFF88DD);
                y += 10;
            }
        });
    }
}

package com.queen.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class MenuScreen extends Screen {
    public MenuScreen() { super(Text.literal("Queen Visuals")); }

    @Override
    protected void init() {
        int x = width / 2 - 75, y = height / 2 - 50;
        add("FullBright", () -> Modules.fullBright, v -> Modules.fullBright = v, x, y);
        add("ESP", () -> Modules.esp, v -> Modules.esp = v, x, y + 24);
        add("Zoom", () -> Modules.zoom, v -> Modules.zoom = v, x, y + 48);
        add("ArrayList", () -> Modules.arrayList, v -> Modules.arrayList = v, x, y + 72);
    }

    private void add(String name, BooleanSupplier get, Consumer<Boolean> set, int x, int y) {
        addDrawableChild(ButtonWidget.builder(label(name, get.getAsBoolean()), b -> {
            set.accept(!get.getAsBoolean());
            b.setMessage(label(name, get.getAsBoolean()));
        }).dimensions(x, y, 150, 20).build());
    }

    private Text label(String n, boolean on) {
        return Text.literal(n + ": " + (on ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, "Queen Visuals", width / 2, height / 2 - 75, 0xFFFF55CC);
    }

    @Override
    public boolean shouldPause() { return false; }
}

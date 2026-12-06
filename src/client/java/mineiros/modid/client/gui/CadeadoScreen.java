package mineiros.modid.client.gui;

import mineiros.modid.network.CadeadoUnlockPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;

public class CadeadoScreen extends Screen {

    private final BlockPos pos;
    private int digito1 = 0;
    private int digito2 = 0;

    private static final int SENHA_CORRETA_1 = 7;
    private static final int SENHA_CORRETA_2 = 6;

    public CadeadoScreen(BlockPos pos) {
        super(Component.literal("Cadeado de Senha"));
        this.pos = pos;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addRenderableWidget(Button.builder(Component.literal("▲"), b -> {
            digito1 = (digito1 + 1) % 10;
        }).bounds(centerX - 40, centerY - 30, 30, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("▼"), b -> {
            digito1 = (digito1 - 1 + 10) % 10;
        }).bounds(centerX - 40, centerY + 20, 30, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("▲"), b -> {
            digito2 = (digito2 + 1) % 10;
        }).bounds(centerX + 10, centerY - 30, 30, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("▼"), b -> {
            digito2 = (digito2 - 1 + 10) % 10;
        }).bounds(centerX + 10, centerY + 20, 30, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("..."), b -> {
            validarSenha();
        }).bounds(centerX - 45, centerY + 55, 90, 20).build());
    }

    private void validarSenha() {
        if (digito1 == SENHA_CORRETA_1 && digito2 == SENHA_CORRETA_2) {
            if (this.minecraft != null && this.minecraft.player != null) {
                this.minecraft.player.displayClientMessage(Component.literal("O cadeado cedeu! Escuto risadas bem longe."), true);
            }
            ClientPlayNetworking.send(new CadeadoUnlockPayload(this.pos));
            this.onClose();
        } else {
            if (this.minecraft != null && this.minecraft.player != null) {
                this.minecraft.player.displayClientMessage(Component.literal("A trava não se move..."), true);
            }
            this.onClose();
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(guiGraphics);

        super.render(guiGraphics, mouseX, mouseY, partialTick);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        guiGraphics.drawCenteredString(this.font, String.valueOf(digito1), centerX - 25, centerY, 0xFFFFFFFF);
        guiGraphics.drawCenteredString(this.font, String.valueOf(digito2), centerX + 25, centerY, 0xFFFFFFFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
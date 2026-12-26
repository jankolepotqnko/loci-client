package loci.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void loci$snow(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        double time = System.currentTimeMillis() % 10_000_000L / 1000.0;

        for (int i = 0; i < 180; i++) {
            int size = 1 + i % 3;
            double speed = 12 + size * 9 + i % 7;
            int y = (int) ((i * 53 + time * speed) % height);
            int x = Math.floorMod((int) (i * 97 + Math.sin(time + i) * 8), width);
            context.fill(x, y, x + size, y + size, 0xCCFFFFFF);
        }

        context.drawTextWithShadow(MinecraftClient.getInstance().textRenderer,
                "Loci Client - Merry Christmas!", 4, 4, 0xFFFF6B6B);
    }
}

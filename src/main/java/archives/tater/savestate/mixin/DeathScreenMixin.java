package archives.tater.savestate.mixin;

import archives.tater.savestate.SaveState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DeathScreen.class)
public class DeathScreenMixin {
    @Inject(
            method = "method_19809",
            at = @At("HEAD"),
            cancellable = true
    )
    private void loadSave(ButtonWidget button, CallbackInfo ci) {
        if (!MinecraftClient.getInstance().isIntegratedServerRunning()) return;
        var server = MinecraftClient.getInstance().getServer();
        if (server == null) return;
        SaveState.loadSave(server);
        ci.cancel();
    }
}

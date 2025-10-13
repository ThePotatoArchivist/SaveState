package archives.tater.savestate.mixin;

import archives.tater.savestate.SaveState;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.MinecraftClient;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity.Respawn;

@Mixin(ServerPlayerEntity.class)
public class ServerPlayerEntityMixin {
	@Shadow @Final
    private MinecraftServer server;

	@Inject(
			method = "setSpawnPoint",
			at = @At("HEAD")
	)
	private void save(Respawn respawn, boolean sendMessage, CallbackInfo ci) {
		if (MinecraftClient.getInstance().isIntegratedServerRunning())
			SaveState.save(server);
	}
}
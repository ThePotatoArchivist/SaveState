package archives.tater.savestate.mixin;

import archives.tater.savestate.SaveState;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayer.RespawnConfig;

@Mixin(ServerPlayer.class)
public class ServerPlayerEntityMixin {
	@Shadow @Final
    private MinecraftServer server;

	@Inject(
			method = "setRespawnPosition",
			at = @At("HEAD")
	)
	private void save(RespawnConfig respawn, boolean sendMessage, CallbackInfo ci) {
		if (Minecraft.getInstance().hasSingleplayerServer())
			SaveState.save(server);
	}
}
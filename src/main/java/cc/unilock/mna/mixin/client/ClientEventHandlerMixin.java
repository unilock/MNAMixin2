package cc.unilock.mna.mixin.client;

import com.mna.events.ClientEventHandler;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = ClientEventHandler.class, remap = false)
public class ClientEventHandlerMixin {
	@Redirect(method = "clientTick", at = @At(value = "INVOKE", target = "Lcom/mna/tools/DidYouKnowHelper;CheckAndShowDidYouKnow(Lnet/minecraft/world/entity/player/Player;Ljava/lang/String;)V"))
	private static void clientTick$CheckAndShowDidYouKnow(Player to, String id) {
		// NO-OP
	}
}

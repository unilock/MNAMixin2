package cc.unilock.mna.mixin;

import com.mna.entities.renderers.player.PlayerRenderEvents;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = PlayerRenderEvents.class, remap = false)
public class PlayerRenderEventsMixin {
	@SubscribeEvent
	private static void dummy(FMLCommonSetupEvent event) {
		// NO-OP
	}
}

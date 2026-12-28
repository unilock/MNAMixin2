package cc.unilock.mna.mixin;

import com.mna.events.FMLClientEventHandlers;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = FMLClientEventHandlers.class, remap = false)
public class FMLClientEventHandlersMixin {
	@SubscribeEvent
	private static void dummy(FMLCommonSetupEvent event) {
		// NO-OP
	}
}

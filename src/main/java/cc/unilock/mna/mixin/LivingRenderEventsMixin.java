package cc.unilock.mna.mixin;

import com.mna.entities.renderers.living.LivingRenderEvents;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = LivingRenderEvents.class, remap = false)
public class LivingRenderEventsMixin {
	@SubscribeEvent
	private static void dummy(FMLCommonSetupEvent event) {
		// NO-OP
	}
}

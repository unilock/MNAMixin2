package cc.unilock.mna.mixin;

import com.mna.effects.particles.EffectParticleSpawner;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EffectParticleSpawner.class, remap = false)
public class EffectParticleSpawnerMixin {
	@Inject(method = "onLivingTick", at = @At("HEAD"), cancellable = true)
	private static void onLivingTick(EntityTickEvent.Pre event, CallbackInfo ci) {
		if (event.getEntity().level().isClientSide()) ci.cancel();
	}
}

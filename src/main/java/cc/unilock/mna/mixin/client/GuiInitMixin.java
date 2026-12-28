package cc.unilock.mna.mixin.client;

import com.mna.gui.GuiInit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GuiInit.class, remap = false)
public class GuiInitMixin {
	@Inject(method = "onClientSetupEvent", at = @At("HEAD"), cancellable = true)
	private static void onClientSetupEvent(CallbackInfo ci) {
		ci.cancel();
	}
}

package cc.unilock.mna.mixin.client;

import com.mna.gui.HUDOverlayRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = HUDOverlayRenderer.class, remap = false)
public class HUDOverlayRendererMixin {
	@Shadow
	public static HUDOverlayRenderer instance;

	static {
		instance = new HUDOverlayRenderer();
	}
}

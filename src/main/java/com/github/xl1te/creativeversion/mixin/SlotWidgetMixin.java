package com.github.xl1te.creativeversion.mixin;

import com.github.xl1te.creativeversion.CreativeVersionClient;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {
	@Inject(method = "extractWidgetRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V", at = @At("TAIL"), require = 0)
	private void creativeversion$markUnavailable(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		SlotWidget self = (SlotWidget) (Object) this;
		if (!CreativeVersionClient.isUnavailable(self.slot().getItem())) {
			return;
		}
		int x = self.getX() + 1, y = self.getY() + 1;
		graphics.fill(x, y, x + 16, y + 16, 0x55FF0000);
		graphics.outline(x, y, 16, 16, 0xFFFF4040);
	}
}

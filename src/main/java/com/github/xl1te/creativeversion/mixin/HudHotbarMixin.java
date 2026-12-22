package com.github.xl1te.creativeversion.mixin;

import com.github.xl1te.creativeversion.CreativeVersionClient;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net.minecraft.client.gui.Hud")
public class HudHotbarMixin {
	@Inject(method = "extractSlot(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IILnet/minecraft/client/DeltaTracker;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;I)V", at = @At("TAIL"), require = 0)
	private void creativeversion$markHotbar(GuiGraphicsExtractor graphics, int x, int y, DeltaTracker delta, Player player, ItemStack stack, int seed, CallbackInfo ci) {
		mark(graphics, x, y, stack);
	}

	@Inject(method = "extractSlot(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IILnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;I)V", at = @At("TAIL"), require = 0)
	private void creativeversion$markHotbar264(GuiGraphicsExtractor graphics, int x, int y, Player player, ItemStack stack, int seed, CallbackInfo ci) {
		mark(graphics, x, y, stack);
	}

	private void mark(GuiGraphicsExtractor graphics, int x, int y, ItemStack stack) {
		if (!CreativeVersionClient.isUnavailable(stack)) {
			return;
		}
		graphics.fill(x, y, x + 16, y + 16, 0x55FF0000);
		graphics.outline(x, y, 16, 16, 0xFFFF4040);
	}
}

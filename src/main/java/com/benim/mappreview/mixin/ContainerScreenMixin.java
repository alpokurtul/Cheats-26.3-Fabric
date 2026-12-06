package com.benim.mappreview.mixin;

import com.benim.mappreview.MapPreviewRenderer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class ContainerScreenMixin {
    @Inject(method = "extractSlot", at = @At("HEAD"))
    private void mappreview$drawPreview(GuiGraphicsExtractor g, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        Slot hovered = ((HoveredSlotAccessor) (Object) this).mappreview_getHoveredSlot();
        if (slot == null || slot != hovered) return;
        MapPreviewRenderer.draw(g, slot.getItem(), 8, 8);
    }
}

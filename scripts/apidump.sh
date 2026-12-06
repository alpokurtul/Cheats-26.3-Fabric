#!/bin/bash
JAR=""
for J in $(find ~/.gradle -name '*.jar' -path '*fabric-loom*' -size +5M 2>/dev/null); do
  if unzip -Z1 "$J" 2>/dev/null | grep -q '^net/minecraft/client/Minecraft.class$'; then JAR="$J"; break; fi
done
echo "JAR=$JAR"
p() { echo "=== $1 ==="; javap -p -cp "$JAR" "$1" 2>&1 | grep -v -E 'static final|^Compiled' | cut -c1-220 | grep -E "${2:-.}"; }
p net.minecraft.world.level.saveddata.maps.MapItemSavedData 'colors|getColor|class|MapItemSavedData\('
p net.minecraft.world.level.saveddata.maps.MapId 'class|MapId\('
p net.minecraft.client.multiplayer.ClientLevel 'getMapData|MapData'
p net.minecraft.core.component.DataComponents 'MAP_ID'
p net.minecraft.world.item.MapItem 'class|getSavedData|getMapId'
p net.minecraft.world.level.material.MapColor 'getColorFromPackedId|getColor|class'
p net.minecraft.client.renderer.texture.DynamicTexture 'DynamicTexture\(|upload|getPixels|class'
p net.minecraft.client.renderer.texture.NativeImage 'setPixel|getPixel|NativeImage\(|class'
p net.minecraft.client.renderer.texture.TextureManager 'register|getTexture|class'
p net.minecraft.client.gui.GuiGraphicsExtractor 'blit|image|texture|Texture'
p net.minecraft.client.gui.screens.inventory.AbstractContainerScreen 'Slot|hovered|Hovered|class'
p net.minecraft.world.inventory.Slot 'getItem|class'
p net.minecraft.world.item.ItemStack 'get\(|getComponents|getOrDefault|class'
p net.minecraft.core.component.DataComponentGetter 'get\(|class'

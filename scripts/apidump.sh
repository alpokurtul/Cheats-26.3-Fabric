#!/bin/bash
JAR=""
for J in $(find ~/.gradle -name '*.jar' -path '*fabric-loom*' -size +5M 2>/dev/null); do
  if unzip -Z1 "$J" 2>/dev/null | grep -q '^net/minecraft/client/Minecraft.class$'; then JAR="$J"; break; fi
done
echo "JAR=$JAR"
d() { echo "=== $1 ==="; javap -public -cp "$JAR" "$1" 2>&1 | grep -v -E 'static final|^Compiled' | cut -c1-230 | grep -E "${2:-.}"; }
d net.minecraft.world.entity.LivingEntity 'swing|===|removeEffect'
d net.minecraft.world.entity.player.Player 'swing|==='
d net.minecraft.world.item.component.SwingAnimation '.'
d net.minecraft.world.entity.Entity 'Rot\(|blockPosition|===|setYRot|setXRot'
d net.minecraft.core.Direction 'fromYRot|getOpposite|===|getApproximateNearest'
d net.minecraft.world.phys.Vec3 'atCenter|===|distanceTo'
d net.minecraft.core.Vec3i 'getCenter|===|atCenter'
d net.minecraft.client.gui.screens.Screen 'width|===|font'
d net.minecraft.world.inventory.ContainerInput '.'
d net.minecraft.client.KeyMapping\$Category '.'
d com.mojang.blaze3d.platform.InputConstants 'isKeyDown|getKey|===|KEY_RSHIFT|Type'
d com.mojang.blaze3d.platform.Window 'getWindow|handle|===|getHandle'
d net.minecraft.client.Minecraft 'keyboardHandler|getWindow|===|screen|Screen'
d net.minecraft.client.KeyboardHandler 'keyPress|===|handleKeybinds|setup'
echo "=== CHECK isKeyDown bytecode ==="
javap -p -c -cp "$JAR" com.mojang.blaze3d.platform.InputConstants 2>&1 | grep -A14 'boolean isKeyDown(int)' | cut -c1-200
echo "=== CHECK Minecraft screen members ==="
javap -p -cp "$JAR" net.minecraft.client.Minecraft 2>&1 | grep -i -E 'screen|gui' | cut -c1-200
echo "=== CHECK Entity glow ==="
javap -p -cp "$JAR" net.minecraft.world.entity.Entity 2>&1 | grep -i glow | cut -c1-200

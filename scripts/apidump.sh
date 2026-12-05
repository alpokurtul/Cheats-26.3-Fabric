#!/bin/bash
# Minecraft jar'ındaki sınıf imzalarını log'a yazar (API keşfi için)
JAR=$(find ~/.gradle -name 'minecraft-*.jar' -size +5M 2>/dev/null | grep -v sources | head -1)
echo "JAR=$JAR"
[ -z "$JAR" ] && exit 0
echo "=== SINIF ADLARI ==="
unzip -Z1 "$JAR" | grep -E '^net/minecraft/client/(Minecraft|KeyMapping|player/LocalPlayer|multiplayer/MultiPlayerGameMode|gui/GuiGraphicsExtractor|gui/screens/Screen|gui/components/events/GuiEventListener|input/.*)\.class$' | sed 's/\.class$//'
echo "=== GRAPHICS / RENDER ADLARI ==="
unzip -Z1 "$JAR" | grep -E '(GuiGraphics|LevelRenderer|RenderType|RenderPipelines|BufferBuilder|VertexConsumer)' | grep -v '\$' | head -40
dump() {
  echo "=== $1 ==="
  javap -public -cp "$JAR" "$1" 2>&1 | head -${2:-80}
}
dump net.minecraft.client.Minecraft 120
dump net.minecraft.client.KeyMapping 40
dump net.minecraft.client.player.LocalPlayer 60
dump net.minecraft.client.multiplayer.MultiPlayerGameMode 60
dump net.minecraft.client.gui.screens.Screen 70
dump net.minecraft.client.gui.GuiGraphicsExtractor 90
dump net.minecraft.world.entity.Entity 100
dump net.minecraft.world.entity.player.Player 40
dump net.minecraft.world.phys.Vec3 40
dump net.minecraft.client.input.KeyEvent 20
dump net.minecraft.client.input.MouseButtonEvent 20

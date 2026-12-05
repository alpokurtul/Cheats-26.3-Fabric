#!/bin/bash
JAR=""
for J in $(find ~/.gradle -name '*.jar' -path '*fabric-loom*' -size +5M 2>/dev/null); do
  if unzip -Z1 "$J" 2>/dev/null | grep -q '^net/minecraft/client/Minecraft.class$'; then JAR="$J"; break; fi
done
echo "JAR=$JAR"
FAPI=$(find ~/.gradle -name 'fabric-*-v*.jar' -o -name 'fabric-api-base*.jar' 2>/dev/null | grep -v sources | head -300)
CP="$JAR"
for F in $FAPI; do CP="$CP:$F"; done
CP="$CP:$(find ~/.gradle -name 'joml-*.jar' | head -1)"
d() { echo "=== $1 ==="; javap -public -cp "$CP" "$1" 2>&1 | grep -v -E 'static final|^Compiled' | cut -c1-230 | head -${2:-200}; }
d net.minecraft.client.input.KeyEvent 30
d net.minecraft.client.input.MouseButtonEvent 30
d net.minecraft.client.gui.components.events.GuiEventListener 40
d net.minecraft.client.gui.components.events.AbstractContainerEventHandler 40
d net.minecraft.world.entity.Entity 400 | grep -E '===|getX|getY|getZ|position|DeltaMovement|setGlow|isInWater|onGround|isOnGround|getEyePosition|distanceTo|setSprinting|isCurrentlyGlowing|getYRot|getXRot|setYRot|setXRot|isInLava|getVehicle|isAlive|getBoundingBox|isInvisible|getId|getType|fallDistance|isPassenger|getName|isInvulnerable'
d net.minecraft.world.entity.LivingEntity 400 | grep -E '===|getHealth|getMaxHealth|isDeadOrDying|hurtTime|getItemBySlot|getOffhandItem|getMainHandItem|isBlocking|getUseItem|addEffect|hasEffect|swing|isUsingItem|getAbsorption'
d net.minecraft.world.entity.player.Player 300 | grep -E '===|getInventory|attack|getAttackStrengthScale|resetAttackStrengthTicker|getAbilities|isCreative|containerMenu|inventoryMenu|isSpectator'
d net.minecraft.world.entity.player.Inventory 100 | grep -E '===|getSelectedSlot|setSelectedSlot|getItem|selected|getNonEquipmentItems|getContainerSize|offhand|items'
d net.minecraft.world.entity.player.Abilities 40
d net.minecraft.client.multiplayer.ClientPacketListener 300 | grep -E '===|send\('
d net.minecraft.network.protocol.game.ServerboundMovePlayerPacket 40
d net.minecraft.network.protocol.game.ServerboundMovePlayerPacket\$StatusOnly 20
d net.minecraft.client.multiplayer.ClientLevel 200 | grep -E '===|entitiesForRendering|getEntity|players\(\)|getBlockState|getChunkSource|getMinY|getMaxY|getMinBuildHeight|getHeight'
d net.minecraft.world.level.BlockGetter 60 | grep -E '===|getBlockState|getFluidState'
d net.minecraft.world.level.block.state.BlockState 200 | grep -E '===|getBlock\(|isAir|getFluidState|getDestroySpeed|is\(|isSolid'
d net.minecraft.world.item.ItemStack 200 | grep -E '===|getItem|is\(|isEmpty|getCount|getDamageValue|getMaxDamage'
d net.minecraft.world.item.Items 5
d net.minecraft.world.phys.Vec3 80 | grep -E '===|add\(|subtract|scale|length|normalize|x;|y;|z;|public double (x|y|z)'
d net.minecraft.core.BlockPos 120 | grep -E '===|BlockPos\(|offset|above|below|relative|getX|getY|getZ|betweenClosed|containing'
d net.minecraft.client.Options 200 | grep -E '===|gamma|keyUp|keyDown|keyLeft|keyRight|keyJump|keyShift|keySprint|keyUse|keyAttack'
d net.minecraft.client.player.ClientInput 40
d net.minecraft.client.player.KeyboardInput 20
d net.minecraft.world.entity.vehicle.boat.Boat 40
d net.minecraft.world.entity.vehicle.AbstractBoat 40
d net.minecraft.world.entity.vehicle.boat.AbstractBoat 40
d net.minecraft.world.effect.MobEffects 3
d net.minecraft.world.effect.MobEffectInstance 30
echo "=== FABRIC API CLASSES ==="
for F in $FAPI; do unzip -Z1 "$F" 2>/dev/null | grep -E 'ClientTickEvents.class|KeyMappingHelper|KeyBindingHelper|HudElementRegistry.class|HudRenderCallback|WorldRenderEvents.class|LevelRenderEvents|ClientLifecycleEvents.class|ScreenEvents.class|ClientPlayConnectionEvents.class|ClientEntityEvents.class' | sed "s#^#$(basename $F): #"; done

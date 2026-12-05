package com.benim.cheats.mixin;

import com.benim.cheats.module.ModuleManager;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "isCurrentlyGlowing", at = @At("HEAD"), cancellable = true)
    private void cheats$glow(CallbackInfoReturnable<Boolean> cir) {
        if (ModuleManager.mobEsp != null && ModuleManager.mobEsp.shouldGlow((Entity) (Object) this)) {
            cir.setReturnValue(true);
        }
    }
}

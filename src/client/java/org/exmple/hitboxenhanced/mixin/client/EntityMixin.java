package org.exmple.hitboxenhanced.mixin.client;

import net.minecraft.world.entity.Entity;
import org.exmple.hitboxenhanced.client.HitboxISpToggles;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "isInvisible", at = @At("HEAD"), cancellable = true)
    private void hitboxenhanced$forceInvisibleFalse(CallbackInfoReturnable<Boolean> cir) {
        Entity entity = (Entity) (Object) this;
        if (!HitboxISpToggles.isEntityTypeIspEnabled(entity.getType())) {
            return;
        }

        if (HitboxISpToggles.GlobalISP) {
            cir.setReturnValue(false);
        }
    }
}


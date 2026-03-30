package org.exmple.hitboxenhanced.mixin.client;

import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.exmple.hitboxenhanced.client.HitboxISpToggles;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityHitboxDebugRenderer.class)
public class EntityHitboxDebugRendererMixin {
    @Unique
    private static final int HITBOX_FILL_COLOR = 0x66CFCFCF;

    @Inject(method = "showHitboxes", at = @At("TAIL"))
    private void hitboxenhanced$renderFilledHitbox(Entity entity, float tickDelta, boolean serverEntity, CallbackInfo ci) {
        Vec3 currentPos = entity.position();
        Vec3 interpolatedPos = entity.getPosition(tickDelta);
        Vec3 renderOffset = interpolatedPos.subtract(currentPos);

        Gizmos.cuboid(entity.getBoundingBox().move(renderOffset), GizmoStyle.fill(HITBOX_FILL_COLOR));
    }

    @Redirect(
        method = "emitGizmos",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;isInvisible()Z")
    )
    private boolean hitboxenhanced$allowInvisibleHitboxForIsp(Entity entity) {
        if (!HitboxISpToggles.isEntityTypeIspEnabled(entity.getType())) {
            return entity.isInvisible();
        }

        if (HitboxISpToggles.GlobalISP) {
            return entity.isInvisible();
        }

        return HitboxISpToggles.HitboxISP ? false : entity.isInvisible();
    }
}



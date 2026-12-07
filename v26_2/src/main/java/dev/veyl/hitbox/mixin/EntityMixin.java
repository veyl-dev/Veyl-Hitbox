package dev.veyl.hitbox.mixin;

import dev.veyl.hitbox.HitboxConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    /**
     * Expands the actual entity bounding box. This affects the visible F3+B outline,
     * client-side entity targeting, and client-side collision calculations.
     */
    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void veylHitbox$expandBoundingBox(CallbackInfoReturnable<AABB> cir) {
        if (!HitboxConfig.isEnabled()) return;

        Entity entity = (Entity) (Object) this;
        if (!HitboxConfig.affects(entity)) return;

        float margin = HitboxConfig.getExtraMargin();
        if (margin <= 0.0F) return;

        cir.setReturnValue(cir.getReturnValue().inflate(margin, margin, margin));
    }
}

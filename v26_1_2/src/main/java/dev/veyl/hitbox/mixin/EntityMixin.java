package dev.veyl.hitbox.mixin;
import dev.veyl.hitbox.HitboxConfig;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "getPickRadius", at = @At("RETURN"), cancellable = true)
    private void veylHitbox$expandTargetingMargin(CallbackInfoReturnable<Float> cir) {
        if (!HitboxConfig.isEnabled()) return;
        Entity entity = (Entity) (Object) this;
        if (!HitboxConfig.affects(entity)) return;
        cir.setReturnValue(Math.min(2.0F, cir.getReturnValue() + HitboxConfig.getExtraMargin()));
    }
}

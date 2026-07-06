package com.cmarfil.hotsnowgolems.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.SnowGolem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Mixin on SnowGolem to prevent heat damage in hot biomes.
 *
 * In vanilla, SnowGolem.aiStep() does two things:
 * 1. Checks biome temperature — if > 1.0F, calls this.hurt(onFire, 1.0F)
 * 2. Places snow layers on the ground (snow trail)
 *
 * We use @Redirect to intercept ONLY the hurt() call triggered by the
 * temperature check, making it return false (no damage). This preserves
 * all other behavior including the snow trail.
 *
 * @author cmarfil
 */
@Mixin(SnowGolem.class)
public abstract class SnowGolemMixin {

    /**
     * Redirects the hurt() call inside aiStep() to do nothing.
     * This is the call that applies heat damage when biome temperature > 1.0F.
     * By returning false, the Snow Golem takes no damage from hot biomes
     * while retaining its snow trail behavior and everything else.
     */
    @Redirect(
        method = "aiStep",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/animal/SnowGolem;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
        )
    )
    private boolean hotSnowGolems$cancelHeatDamage(SnowGolem instance, DamageSource source, float amount) {
        // Simply return false — no damage is applied.
        // The snow trail and all other SnowGolem behaviors remain intact.
        return false;
    }
}

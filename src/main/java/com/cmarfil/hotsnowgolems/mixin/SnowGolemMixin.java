package com.cmarfil.hotsnowgolems.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Mixin on SnowGolem to prevent heat damage in hot biomes.
 *
 * In vanilla MC 26.2, SnowGolem.aiStep() uses the EnvironmentAttributes system
 * to check SNOW_GOLEM_MELTS. If true, it calls:
 *   this.hurtServer(serverLevel, this.damageSources().onFire(), 1.0F)
 *
 * We use @Redirect to intercept ONLY the hurtServer() call triggered by the
 * melting check, making it return false (no damage applied). This preserves
 * all other behavior including the snow trail placement and mob griefing checks.
 *
 * @author cmarfil
 */
@Mixin(SnowGolem.class)
public abstract class SnowGolemMixin {

    /**
     * Redirects the hurtServer() call inside aiStep() to do nothing.
     * This is the call that applies heat/melting damage when the
     * SNOW_GOLEM_MELTS environment attribute is true.
     * By returning false, the Snow Golem takes no damage from hot biomes
     * while retaining its snow trail behavior and everything else.
     */
    @Redirect(
        method = "aiStep",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/animal/golem/SnowGolem;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"
        )
    )
    private boolean hotSnowGolems$cancelHeatDamage(SnowGolem instance, ServerLevel level, DamageSource source, float amount) {
        // Simply return false — no damage is applied.
        // The snow trail and all other SnowGolem behaviors remain intact.
        return false;
    }
}

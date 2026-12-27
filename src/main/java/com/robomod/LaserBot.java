package com.robomod;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class LaserBot extends RobotEntity {
    private int charge;

    public LaserBot(EntityType<? extends RobotEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) { charge = 0; return; }
        getLookControl().setLookAt(target, 30f, 30f);
        if (distanceToSqr(target) > 144 || !hasLineOfSight(target)) getNavigation().moveTo(target, 1.0);
        else getNavigation().stop();
        if (!hasLineOfSight(target)) { charge = 0; return; }
        charge++;
        Vec3 eye = getEyePosition();
        Vec3 aim = target.position().add(0, target.getBbHeight() * 0.5, 0).subtract(eye);
        if (charge >= 25) level.sendParticles(ParticleTypes.ELECTRIC_SPARK, eye.x, eye.y, eye.z, 4, 0.2, 0.2, 0.2, 0.05);
        if (charge == 25) Beams.sound(level, eye, SoundEvents.BEACON_ACTIVATE, 1f, 2f);
        if (charge >= 40) {
            charge = 0;
            Beams.sound(level, eye, SoundEvents.FIREWORK_ROCKET_BLAST, 1.5f, 1.8f);
            for (LivingEntity e : Beams.fire(level, this, eye, aim, 24, new DustParticleOptions(0xFF2020, 1.0f))) {
                e.hurtServer(level, damageSources().indirectMagic(this, this), 5f);
                e.igniteForSeconds(2f);
            }
        }
    }
}

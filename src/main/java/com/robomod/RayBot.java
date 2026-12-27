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

public class RayBot extends RobotEntity {
    private int charge;

    public RayBot(EntityType<? extends RobotEntity> type, Level level) {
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
        if (charge < 50) return;
        // Gravity ray: a sustained beam that slows and drags the target in
        if (charge % 5 == 0) {
            Beams.sound(level, eye, SoundEvents.BEACON_AMBIENT, 2f, 1.8f);
            for (LivingEntity e : Beams.fire(level, this, eye, aim, 20, new DustParticleOptions(0xB040FF, 1.8f))) {
                e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1));
                e.hurtServer(level, damageSources().indirectMagic(this, this), 2f);
                Vec3 pull = position().subtract(e.position()).normalize().scale(0.25);
                e.push(pull.x, 0.08, pull.z);
                e.hurtMarked = true;
                level.sendParticles(ParticleTypes.REVERSE_PORTAL, e.getX(), e.getY() + 1, e.getZ(), 15, 0.4, 0.6, 0.4, 0.05);
            }
        }
        if (charge >= 90) charge = 0;
    }
}

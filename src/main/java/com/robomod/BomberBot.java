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

public class BomberBot extends RobotEntity {
    private int fuse;

    public BomberBot(EntityType<? extends RobotEntity> type, Level level) {
        super(type, level);
    }

    @Override protected boolean usesMelee() { return true; }

    // It explodes instead of hitting.
    @Override public boolean doHurtTarget(ServerLevel level, net.minecraft.world.entity.Entity target) { return false; }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        LivingEntity target = getTarget();
        if (target != null && target.isAlive() && distanceToSqr(target) < 9 && hasLineOfSight(target)) {
            if (fuse == 0) Beams.sound(level, position(), SoundEvents.CREEPER_PRIMED, 1.5f, 1.4f);
            fuse++;
            setGlowingTag(fuse % 6 < 3);
            level.sendParticles(ParticleTypes.FLAME, getX(), getY() + 1.4, getZ(), 6, 0.3, 0.2, 0.3, 0.03);
        } else if (fuse > 0) {
            fuse--;
            setGlowingTag(false);
        }
        if (fuse >= 30) {
            level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + 0.7, getZ(), 120, 0.2, 0.2, 0.2, 0.5);
            level.explode(this, getX(), getY() + 0.5, getZ(), 3.0f, Level.ExplosionInteraction.MOB);
            discard();
        }
    }
}

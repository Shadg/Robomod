package com.robomod;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import java.util.List;

/** Shared beam and effect helpers. */
public final class Beams {
    private Beams() {}

    public static void sound(ServerLevel level, Vec3 p, SoundEvent s, float volume, float pitch) {
        level.playSound(null, p.x, p.y, p.z, s, SoundSource.HOSTILE, volume, pitch);
    }

    /** Draws a beam that stops at blocks and returns every living thing it passed through. */
    public static List<LivingEntity> fire(ServerLevel level, LivingEntity owner, Vec3 from, Vec3 dir, double range, ParticleOptions particle) {
        Vec3 end = from.add(dir.normalize().scale(range));
        end = level.clip(new ClipContext(from, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, owner)).getLocation();
        Vec3 delta = end.subtract(from);
        int steps = (int) (delta.length() * 3);
        for (int i = 2; i < steps; i++) {
            Vec3 p = from.add(delta.scale(i / (double) steps));
            level.sendParticles(particle, p.x, p.y, p.z, 1, 0, 0, 0, 0);
        }
        Vec3 stop = end;
        return level.getEntitiesOfClass(LivingEntity.class, new AABB(from, stop).inflate(1.0),
                e -> e != owner && e.isAlive() && !(owner instanceof RobotEntity && e instanceof RobotEntity)
                        && e.getBoundingBox().inflate(0.3).clip(from, stop).isPresent());
    }
}

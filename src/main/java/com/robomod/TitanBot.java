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
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.EntitySpawnReason;

public class TitanBot extends RobotEntity {
    private final ServerBossEvent bar = new ServerBossEvent(Component.translatable("entity.robomod.titan_bot"),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_10);
    private int timer;
    private int attack;

    public TitanBot(EntityType<? extends RobotEntity> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        xpReward = 500;
    }

    @Override protected boolean usesMelee() { return true; }
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean causeFallDamage(double distance, float multiplier, net.minecraft.world.damagesource.DamageSource source) { return false; }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bar.removePlayer(player);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        bar.setProgress(getHealth() / getMaxHealth());
        boolean enraged = getHealth() < getMaxHealth() / 2;
        if (enraged) {
            bar.setColor(BossEvent.BossBarColor.PURPLE);
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY() + 2.5, getZ(), 6, 1, 1.5, 1, 0.1);
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) { timer = 0; return; }

        timer++;
        Vec3 core = position().add(0, 3, 0);
        if (timer < (enraged ? 60 : 100)) return;
        int t = timer - (enraged ? 60 : 100);
        if (t == 0) {
            attack = random.nextInt(4);
            Beams.sound(level, core, SoundEvents.WARDEN_SONIC_CHARGE, 3f, 0.8f);
        }
        // one second warning so players can dodge
        if (t < 20) {
            level.sendParticles(ParticleTypes.END_ROD, core.x, core.y, core.z, 8, 1.2, 1.2, 1.2, 0.02);
            return;
        }
        Vec3 aim = target.position().add(0, 1, 0).subtract(core);
        switch (attack) {
            case 0 -> { // sweeping laser fan
                double angle = Math.toRadians((t - 40) * 2.5);
                Vec3 dir = aim.yRot((float) angle);
                for (LivingEntity e : Beams.fire(level, this, core, dir, 30, new DustParticleOptions(0xFF3010, 2.0f)))
                    e.hurtServer(level, damageSources().indirectMagic(this, this), 7f);
                if (t % 4 == 0) Beams.sound(level, core, SoundEvents.FIREWORK_ROCKET_BLAST, 2f, 1.5f);
                if (t >= 60) timer = 0;
            }
            case 1 -> { // sonic cannon
                Beams.sound(level, core, SoundEvents.WARDEN_SONIC_BOOM, 3f, 1f);
                for (LivingEntity e : Beams.fire(level, this, core, aim, 32, ParticleTypes.SONIC_BOOM)) {
                    e.hurtServer(level, damageSources().sonicBoom(this), 12f);
                    e.push(aim.x * 0.1, 0.6, aim.z * 0.1);
                    e.hurtMarked = true;
                }
                timer = 0;
            }
            case 2 -> { // ground slam shockwave
                double r = (t - 19) * 0.8;
                for (int i = 0; i < 72; i++) {
                    double a = i * Math.PI / 36;
                    level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, getX() + Math.cos(a) * r, getY() + 0.2, getZ() + Math.sin(a) * r, 1, 0, 0.1, 0, 0.02);
                }
                for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(r, 1, r))) {
                    if (e instanceof RobotEntity || !e.onGround() || Math.abs(distanceTo(e) - r) > 1) continue; // jump over it
                    e.hurtServer(level, damageSources().mobAttack(this), 10f);
                    e.push(0, 0.9, 0);
                    e.hurtMarked = true;
                }
                if (t == 20) level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY(), getZ(), 1, 0, 0, 0, 0);
                if (t >= 34) timer = 0;
            }
            default -> { // call helpers, capped
                if (level.getEntitiesOfClass(RobotEntity.class, getBoundingBox().inflate(24)).size() < 6) {
                    spawn(level, RoboMod.LASER_BOT, 3);
                    spawn(level, RoboMod.BOMBER_BOT, -3);
                    if (enraged) spawn(level, RoboMod.RAY_BOT, 0);
                }
                timer = 0;
            }
        }
    }

    private void spawn(ServerLevel level, EntityType<? extends RobotEntity> type, int dx) {
        RobotEntity bot = type.create(level, EntitySpawnReason.MOB_SUMMONED);
        if (bot == null) return;
        bot.setPos(getX() + dx, getY() + 0.5, getZ() + 3);
        level.addFreshEntity(bot);
        level.sendParticles(ParticleTypes.REVERSE_PORTAL, bot.getX(), bot.getY() + 1, bot.getZ(), 60, 0.3, 0.8, 0.3, 0.1);
    }
}

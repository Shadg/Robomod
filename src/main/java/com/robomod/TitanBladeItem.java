package com.robomod;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TitanBladeItem extends Item {
    public TitanBladeItem(Properties props) { super(props); }

    /** Right click: shockwave around the player. */
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel server) {
            Beams.sound(server, player.position(), SoundEvents.WARDEN_SONIC_BOOM, 1.5f, 1.3f);
            for (int i = 0; i < 90; i++) {
                double a = i * Math.PI / 45;
                server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, player.getX(), player.getY() + 0.3, player.getZ(), 0, Math.cos(a), 0, Math.sin(a), 0.6);
            }
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(6, 2, 6), e -> e != player)) {
                e.hurtServer(server, player.damageSources().indirectMagic(player, player), 10f);
                e.push((e.getX() - player.getX()) * 0.3, 0.6, (e.getZ() - player.getZ()) * 0.3);
                e.hurtMarked = true;
            }
            player.getCooldowns().addCooldown(player.getItemInHand(hand), 120);
        }
        return InteractionResult.SUCCESS;
    }
}

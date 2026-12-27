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

public class BeamItem extends Item {
    private final boolean gravity;

    public BeamItem(Properties props, boolean gravity) {
        super(props);
        this.gravity = gravity;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel server) {
            Beams.sound(server, player.position(), gravity ? SoundEvents.BEACON_ACTIVATE : SoundEvents.FIREWORK_ROCKET_BLAST, 1f, 1.8f);
            var particle = new DustParticleOptions(gravity ? 0xB040FF : 0x20E0FF, 1.2f);
            for (LivingEntity e : Beams.fire(server, player, player.getEyePosition().add(0, -0.2, 0), player.getLookAngle(), 32, particle)) {
                e.hurtServer(server, player.damageSources().indirectMagic(player, player), gravity ? 4f : 9f);
                if (gravity) {
                    e.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 40, 2));
                    e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
                } else {
                    e.igniteForSeconds(4f);
                }
            }
            player.getCooldowns().addCooldown(player.getItemInHand(hand), gravity ? 60 : 12);
        }
        return InteractionResult.SUCCESS;
    }
}

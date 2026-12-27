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
import net.minecraft.world.entity.EntitySpawnReason;

public class TitanBeaconItem extends Item {
    public TitanBeaconItem(Properties props) { super(props); }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel server) {
            TitanBot boss = RoboMod.TITAN_BOT.create(server, EntitySpawnReason.MOB_SUMMONED);
            if (boss == null) return InteractionResult.FAIL;
            var look = player.getLookAngle();
            boss.setPos(player.getX() + look.x * 8, player.getY() + 1, player.getZ() + look.z * 8);
            server.addFreshEntity(boss);
            server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, boss.getX(), boss.getY() + 2, boss.getZ(), 3, 1, 1, 1, 0);
            server.sendParticles(ParticleTypes.END_ROD, boss.getX(), boss.getY() + 2, boss.getZ(), 200, 0.5, 6, 0.5, 0.1);
            Beams.sound(server, boss.position(), SoundEvents.WARDEN_EMERGE, 4f, 0.7f);
            if (!player.isCreative()) player.getItemInHand(hand).shrink(1);
        }
        return InteractionResult.SUCCESS;
    }
}

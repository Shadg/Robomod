package com.robomod.client;

import com.robomod.RoboMod;
import com.robomod.RobotEntity;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;

public class RoboModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        register(RoboMod.LASER_BOT, "laser_bot", RobotModel::laser_bot, 1.0f);
        register(RoboMod.RAY_BOT, "ray_bot", RobotModel::ray_bot, 1.0f);
        register(RoboMod.BOMBER_BOT, "bomber_bot", RobotModel::bomber_bot, 1.0f);
        register(RoboMod.TITAN_BOT, "titan_bot", RobotModel::titan_bot, 2.4f);
    }

    private static <T extends RobotEntity> void register(EntityType<T> type, String name,
            EntityModelLayerRegistry.TexturedModelDataProvider model, float size) {
        ModelLayerLocation layer = new ModelLayerLocation(RoboMod.id(name), "main");
        EntityModelLayerRegistry.registerModelLayer(layer, model);
        EntityRenderers.register(type, ctx -> new RobotRenderer<T>(ctx, layer, name, size));
    }
}

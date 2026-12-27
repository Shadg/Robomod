package com.robomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.robomod.RoboMod;
import com.robomod.RobotEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class RobotRenderer<T extends RobotEntity> extends MobRenderer<T, LivingEntityRenderState, RobotModel> {
    private final Identifier texture;
    private final float size;

    public RobotRenderer(EntityRendererProvider.Context ctx, ModelLayerLocation layer, String name, float size) {
        super(ctx, new RobotModel(ctx.bakeLayer(layer)), 0.5f * size);
        this.texture = RoboMod.id("textures/entity/" + name + ".png");
        this.size = size;
    }

    @Override public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
    @Override public Identifier getTextureLocation(LivingEntityRenderState state) { return texture; }
    @Override protected void scale(LivingEntityRenderState state, PoseStack pose) { pose.scale(size, size, size); }
}

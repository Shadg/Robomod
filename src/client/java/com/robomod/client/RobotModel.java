package com.robomod.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class RobotModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart head, rightArm, leftArm, rightLeg, leftLeg;

    public RobotModel(ModelPart root) {
        super(root);
        head = root.getChild("head");
        rightArm = root.hasChild("right_arm") ? root.getChild("right_arm") : null;
        leftArm = root.hasChild("left_arm") ? root.getChild("left_arm") : null;
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        head.yRot = state.yRot * ((float) Math.PI / 180f);
        head.xRot = state.xRot * ((float) Math.PI / 180f);
        float swing = (float) Math.cos(state.walkAnimationPos * 0.66f) * state.walkAnimationSpeed;
        rightLeg.xRot = swing;
        leftLeg.xRot = -swing;
        if (rightArm != null) rightArm.xRot = -swing * 0.8f;
        if (leftArm != null) leftArm.xRot = swing * 0.8f;
    }

    public static LayerDefinition laser_bot() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4f, -8f, -4f, 8f, 8f, 8f).texOffs(32, 0).addBox(-1f, -12f, -1f, 2f, 4f, 2f), PartPose.offset(0.0f, 0.0f, 0.0f));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(40, 0).addBox(-5f, 0f, -3f, 10f, 12f, 6f), PartPose.offset(0.0f, 0.0f, 0.0f));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(72, 0).addBox(-2f, -2f, -2f, 4f, 13f, 4f), PartPose.offset(-7.0f, 2.0f, 0.0f));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(88, 0).addBox(-2f, -2f, -2f, 4f, 13f, 4f), PartPose.offset(7.0f, 2.0f, 0.0f));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(104, 0).addBox(-2f, 0f, -2f, 4f, 12f, 4f), PartPose.offset(-2.5f, 12.0f, 0.0f));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 18).addBox(-2f, 0f, -2f, 4f, 12f, 4f), PartPose.offset(2.5f, 12.0f, 0.0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition ray_bot() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4f, -8f, -4f, 8f, 8f, 8f).texOffs(32, 0).addBox(-1f, -12f, -1f, 2f, 4f, 2f), PartPose.offset(0.0f, 0.0f, 0.0f));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(40, 0).addBox(-5f, 0f, -3f, 10f, 12f, 6f), PartPose.offset(0.0f, 0.0f, 0.0f));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(72, 0).addBox(-2f, -2f, -2f, 4f, 13f, 4f), PartPose.offset(-7.0f, 2.0f, 0.0f));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(88, 0).addBox(-2f, -2f, -2f, 4f, 13f, 4f), PartPose.offset(7.0f, 2.0f, 0.0f));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(104, 0).addBox(-2f, 0f, -2f, 4f, 12f, 4f), PartPose.offset(-2.5f, 12.0f, 0.0f));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 18).addBox(-2f, 0f, -2f, 4f, 12f, 4f), PartPose.offset(2.5f, 12.0f, 0.0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition bomber_bot() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5f, -8f, -5f, 10f, 8f, 10f).texOffs(40, 0).addBox(-1f, -12f, -1f, 2f, 4f, 2f), PartPose.offset(0.0f, 8.0f, 0.0f));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(48, 0).addBox(-6f, 0f, -6f, 12f, 11f, 12f), PartPose.offset(0.0f, 8.0f, 0.0f));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(96, 0).addBox(-2f, 0f, -2f, 4f, 5f, 4f), PartPose.offset(-3.0f, 19.0f, 0.0f));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(112, 0).addBox(-2f, 0f, -2f, 4f, 5f, 4f), PartPose.offset(3.0f, 19.0f, 0.0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition titan_bot() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4f, -8f, -4f, 8f, 8f, 8f).texOffs(32, 0).addBox(-1f, -12f, -1f, 2f, 4f, 2f), PartPose.offset(0.0f, 0.0f, 0.0f));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(40, 0).addBox(-8f, 0f, -4f, 16f, 12f, 8f).texOffs(88, 0).addBox(-12f, -2f, -3f, 4f, 6f, 6f).texOffs(108, 0).addBox(8f, -2f, -3f, 4f, 6f, 6f), PartPose.offset(0.0f, 0.0f, 0.0f));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 20).addBox(-4f, -2f, -3f, 6f, 15f, 6f), PartPose.offset(-11.0f, 3.0f, 0.0f));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(24, 20).addBox(-2f, -2f, -3f, 6f, 15f, 6f), PartPose.offset(11.0f, 3.0f, 0.0f));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(48, 20).addBox(-3f, 0f, -3f, 6f, 12f, 6f), PartPose.offset(-4.0f, 12.0f, 0.0f));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(72, 20).addBox(-3f, 0f, -3f, 6f, 12f, 6f), PartPose.offset(4.0f, 12.0f, 0.0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

}

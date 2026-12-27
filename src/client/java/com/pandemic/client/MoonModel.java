package com.pandemic.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class MoonModel extends EntityModel<LivingEntityRenderState> {
	public MoonModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition mesh() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("moon", CubeListBuilder.create().texOffs(0, 0).addBox(-8F, -8F, -8F, 16F, 16F, 16F).texOffs(0, 0).addBox(-10F, -6F, -6F, 20F, 12F, 12F).texOffs(0, 0).addBox(-6F, -10F, -6F, 12F, 20F, 12F).texOffs(0, 0).addBox(-6F, -6F, -10F, 12F, 12F, 20F),
				PartPose.offset(0.0F, 14.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}

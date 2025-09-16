package com.danilon4ig.mw_attributes.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class TriplexBlockModel {

	public static final ModelLayerLocation LAYER_LOCATION =
			new ModelLayerLocation(new ResourceLocation("mw_attributes", "triplex_block"), "main");

	private final ModelPart bb_main;

	public TriplexBlockModel(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create()
						.texOffs(0, 0).addBox(-8.0F, 0.0F, -8.0F, 16.0F, 3.0F, 16.0F)
						.texOffs(0, 0).addBox(-8.0F, 3.0F, -8.0F, 16.0F, 2.0F, 13.0F)
						.texOffs(0, 0).addBox(-7.0F, 5.0F, -8.0F, 14.0F, 5.0F, 12.0F)
						.texOffs(0, 0).addBox(-7.0F, 10.0F, -8.0F, 14.0F, 1.0F, 11.0F)
						.texOffs(0, 0).addBox(-2.75F, 6.2F, 3.0F, 5.5F, 2.8F, 2.0F),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		bb_main.addOrReplaceChild("Window3right_r1",
				CubeListBuilder.create()
						.texOffs(0,0)
						.addBox(-3.5F, -2.8F, 0.0F, 5.5F, 2.8F, 2.0F),
				PartPose.offsetAndRotation(-5.8F, 9.0F, 3.9F, 0.0F, 0.3927F, 0.0F));

		bb_main.addOrReplaceChild("Window1left_r1",
				CubeListBuilder.create()
						.texOffs(0,0)
						.addBox(-4.0F, -2.8F, 0.0F, 5.5F, 2.8F, 2.0F),
				PartPose.offsetAndRotation(7.7F, 9.0F, 4.7F, 0.0F, -0.3927F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
							   int packedLight, int packedOverlay,
							   float red, float green, float blue, float alpha) {
		poseStack.pushPose();
		// переворачиваем по Y
		poseStack.scale(1f, -1f, 1f);
		// сдвиг вниз на 1.5 блока
		poseStack.translate(0.0, -1.5, 0.0); // можно точнее подогнать, если нужно
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		poseStack.popPose();
	}
}

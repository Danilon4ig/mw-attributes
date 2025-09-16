package com.danilon4ig.mw_attributes.renderer;

import com.danilon4ig.mw_attributes.MW_attributes;
import com.danilon4ig.mw_attributes.client.ModModelLayers;
import com.danilon4ig.mw_attributes.client.model.TriplexBlockModel;
import com.danilon4ig.mw_attributes.entity.TriplexBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class TriplexBlockRenderer implements BlockEntityRenderer<TriplexBlockEntity> {

    private final TriplexBlockModel model;
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(MW_attributes.MODID, "textures/block/triplex_block.png");

    public TriplexBlockRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new TriplexBlockModel(context.bakeLayer(ModModelLayers.TRIPLEX));
    }

    @Override
    public void render(TriplexBlockEntity tile, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {

        poseStack.pushPose();

        // Подготовка позиции: центрируем по X/Z, поднимаем по Y на 1 блок (поправь при необходимости)
        poseStack.translate(0.5D, 1.0D, 0.5D);
        // инвертируем Y, если модель смотрит вверх ногами (тестируй)
        // poseStack.scale(1f, -1f, -1f);

        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));

        model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);

        poseStack.popPose();
    }
}

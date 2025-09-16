package com.danilon4ig.mw_attributes.client;

import com.danilon4ig.mw_attributes.MW_attributes;
import com.danilon4ig.mw_attributes.block.entity.ModBlockEntities;
import com.danilon4ig.mw_attributes.client.model.TriplexBlockModel;
import com.danilon4ig.mw_attributes.renderer.TriplexBlockRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MW_attributes.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModClientEvents {

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.TRIPLEX, TriplexBlockModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.TRIPLEX_BLOCK_ENTITY.get(), TriplexBlockRenderer::new);
    }
}

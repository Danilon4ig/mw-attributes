package com.danilon4ig.mw_attributes;

import com.danilon4ig.mw_attributes.block.ModBlocks;
import com.danilon4ig.mw_attributes.block.entity.ModBlockEntities;
import com.danilon4ig.mw_attributes.item.ModCreativeTabs;
import com.danilon4ig.mw_attributes.item.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(MW_attributes.MODID)
public class MW_attributes {

    public static final String MODID = "mw_attributes";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MW_attributes() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        ModBlockEntities.register(modEventBus);

        // Регистрация на Forge EventBus
        MinecraftForge.EVENT_BUS.register(this);

        LOGGER.info("MW Attributes successfully loaded");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
        }
    }
}

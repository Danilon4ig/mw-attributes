package com.danilon4ig.mw_attributes.item;

import com.danilon4ig.mw_attributes.MW_attributes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MW_attributes.MODID);

    public static final RegistryObject<CreativeModeTab> MW_ATTRIBUTES_TAB = CREATIVE_MOD_TABS.register("mw_attributes_tab",
            () -> CreativeModeTab.builder().icon( ()-> new ItemStack(ModItems.COFFEE_CUP.get()))
                    .title(Component.translatable("creativetab.mw_attributes"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.COFFEE_CUP.get());
                        pOutput.accept(ModItems.TRIPLEX_BLOCK_ITEM.get());
                        pOutput.accept(ModItems.TRIPLEX_TOP_ITEM.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}

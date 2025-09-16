package com.danilon4ig.mw_attributes.item;

import com.danilon4ig.mw_attributes.MW_attributes;
import com.danilon4ig.mw_attributes.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MW_attributes.MODID);

    public static final RegistryObject<Item> COFFEE_CUP = ITEMS.register("coffee_cup",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<BlockItem> TRIPLEX_BLOCK_ITEM = ITEMS.register("triplex_block",
            () -> new BlockItem(ModBlocks.TRIPLEX_BLOCK.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> TRIPLEX_TOP_ITEM = ITEMS.register("triplex_top",
            () -> new BlockItem(ModBlocks.TRIPLEX_TOP.get(), new Item.Properties())); // TODO: Починить отображение текстуры на OBJ модели

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

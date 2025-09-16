package com.danilon4ig.mw_attributes.block;

import com.danilon4ig.mw_attributes.MW_attributes;
import com.danilon4ig.mw_attributes.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MW_attributes.MODID);

    // TriplexBlock
    public static final RegistryObject<Block> TRIPLEX_BLOCK = registerBlock("triplex",
            TriplexBlock::new);

    // TriplexBlockItem
    public static final RegistryObject<Item> TRIPLEX_BLOCK_ITEM = registerBlockItem("triplex", TRIPLEX_BLOCK);

    public static final RegistryObject<Block> TRIPLEX_TOP = registerBlock("triplex_top",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));

    //???

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        return BLOCKS.register(name, block);
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}

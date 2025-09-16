package com.danilon4ig.mw_attributes.block.entity;

import com.danilon4ig.mw_attributes.MW_attributes;
import com.danilon4ig.mw_attributes.block.ModBlocks;
import com.danilon4ig.mw_attributes.entity.TriplexBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MW_attributes.MODID);

    public static final RegistryObject<BlockEntityType<TriplexBlockEntity>> TRIPLEX_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("triplex_block_entity",
                    () -> BlockEntityType.Builder.of(
                            TriplexBlockEntity::new,
                            ModBlocks.TRIPLEX_BLOCK.get()
                    ).build(null) // стандартно: build(null)
            );

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}

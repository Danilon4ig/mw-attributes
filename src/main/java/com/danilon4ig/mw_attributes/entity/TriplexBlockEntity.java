package com.danilon4ig.mw_attributes.entity;

import com.danilon4ig.mw_attributes.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class TriplexBlockEntity extends BlockEntity {
    public TriplexBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.TRIPLEX_BLOCK_ENTITY.get(), pos, state);
    }
}

package com.danilon4ig.mw_attributes.block;

import com.danilon4ig.mw_attributes.entity.TriplexBlockEntity;
import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public class TriplexBlock extends BaseEntityBlock {

    private static final Logger LOGGER = LogUtils.getLogger();

    public TriplexBlock() {
        super(BlockBehaviour.Properties.of().strength(2.0f));
        LOGGER.debug("Triplex block is here!");
    }

    @Override
    public @NotNull RenderShape getRenderShape(@NotNull BlockState state) {
        // Hey, motherfucker! Don`t render fucking json-model
        return RenderShape.INVISIBLE;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        // Return BlockEntity
        return new TriplexBlockEntity(pos, state);
    }
}

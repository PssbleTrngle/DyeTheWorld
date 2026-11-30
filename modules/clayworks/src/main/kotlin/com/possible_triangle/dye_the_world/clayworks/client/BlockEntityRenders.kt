package com.possible_triangle.dye_the_world.clayworks.client

import com.teamabnormals.blueprint.client.MemoizedBEWLR
import com.teamabnormals.clayworks.client.DecoratedPotBlockEntityWithoutLevelRenderer
import net.minecraft.core.BlockPos
import net.minecraft.core.Holder
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions

fun Holder<Block>.potClientExtensions(): IClientItemExtensions =
    MemoizedBEWLR.asCustomItemRenderer { dispatcher, entityModelSet ->
        DecoratedPotBlockEntityWithoutLevelRenderer(
            dispatcher,
            entityModelSet,
            DecoratedPotBlockEntity(BlockPos.ZERO, value().defaultBlockState()),
        )
    }

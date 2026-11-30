package com.possible_triangle.dye_the_world.supplementaries.data

import com.possible_triangle.dye_the_world.extensions.createId
import com.possible_triangle.dye_the_world.extensions.createVariant
import com.possible_triangle.dye_the_world.registrate.dye
import com.possible_triangle.dye_the_world.supplementaries.SUPPLEMENTARIES
import com.tterrag.registrate.builders.BlockBuilder
import com.tterrag.registrate.builders.ItemBuilder
import net.mehvahdjukaar.supplementaries.common.block.blocks.AbstractPresentBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.PresentBlock
import net.minecraft.world.item.Item
import net.neoforged.neoforge.client.model.generators.ConfiguredModel

fun <T : AbstractPresentBlock, P> BlockBuilder<T, P>.presentBlockstate() =
    blockstate { context, provider ->
        provider.createVariant(context) { state ->
            val packed = state.getValue(PresentBlock.PACKED)
            val suffix = if (packed) "_closed" else "_opened"

            val parent = SUPPLEMENTARIES.createId("block/present" + suffix + "_template")
            val sideTexture = SUPPLEMENTARIES.createId("block/$type/side_$dye")
            val model =
                provider
                    .models()
                    .withExistingParent("block/$type/$dye$suffix", parent)
                    .texture("bottom", SUPPLEMENTARIES.createId("block/presents/bottom_$dye"))
                    .texture("top", SUPPLEMENTARIES.createId("block/presents/top_$dye"))
                    .texture("side", sideTexture)
                    .texture("particle", sideTexture)

            ConfiguredModel
                .builder()
                .modelFile(model)
        }
    }

fun <T : Item, P> ItemBuilder<T, P>.presentItemModel() =
    model { context, provider ->
        provider.withExistingParent(
            context.name,
            SUPPLEMENTARIES.createId("block/" + type + "/" + dye + "_closed"),
        )
    }

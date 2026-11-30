package com.possible_triangle.dye_the_world.supplementaries.data

import com.possible_triangle.dye_the_world.blockOf
import com.possible_triangle.dye_the_world.extensions.createVariant
import com.possible_triangle.dye_the_world.extensions.defineUnlocking
import com.possible_triangle.dye_the_world.registrate.dye
import com.possible_triangle.dye_the_world.registrate.dyeingRecipe
import com.tterrag.registrate.builders.BlockBuilder
import com.tterrag.registrate.builders.ItemBuilder
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.ShapedRecipeBuilder.shaped
import net.minecraft.world.item.Item
import net.minecraft.world.level.ItemLike
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.HorizontalDirectionalBlock
import net.minecraft.world.level.block.state.properties.BlockStateProperties
import net.neoforged.neoforge.client.model.generators.ConfiguredModel
import java.util.function.Supplier

fun <T : Block, P> BlockBuilder<T, P>.candleHolderBlockState() =
    blockstate { context, provider ->
        val candle = dye.blockOf("candle")

        provider.createVariant(context) { state ->
            val lit = state.getValue(BlockStateProperties.LIT)
            val candles = state.getValue(BlockStateProperties.CANDLES)
            val facing = state.getValue(HorizontalDirectionalBlock.FACING)
            val face = state.getValue(BlockStateProperties.ATTACH_FACE)

            val suffix = face.serializedName + "_" + candles
            val litSuffix = if (lit) "_lit" else ""
            val parent = context.id.withPath("block/candle_holders/$suffix")
            val model =
                provider
                    .models()
                    .withExistingParent("block/candle_holders/" + dye + "_" + suffix + litSuffix, parent)
                    .texture("all", provider.blockTexture(candle).withSuffix(litSuffix))

            ConfiguredModel
                .builder()
                .modelFile(model)
                .rotationY(facing.toYRot().toInt() + 180)
        }
    }

fun <T : Item, P> ItemBuilder<T, P>.candleHolderItemModel() =
    model { context, provider ->
        provider.generated(context, context.id.withPath("item/candle_holders/$dye"))
    }

fun <T : Item, P> ItemBuilder<T, P>.candleHolderRecipe(
    base: Supplier<out ItemLike>,
    metal: ItemLike,
) = recipe { context, provider ->
    provider.dyeingRecipe(dye, base.get(), context)

    shaped(RecipeCategory.DECORATIONS, context.get())
        .pattern("C")
        .pattern("N")
        .defineUnlocking('C', dye.blockOf("candle"))
        .define('N', metal)
        .group(type.dropLast(1))
        .save(provider)
}

fun <T : Block, P> BlockBuilder<T, P>.candleHolderLoot() =
    loot { provider, block ->
        val table = provider.createCandleDrops(block)
        provider.add(block, table)
    }

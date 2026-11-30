package com.possible_triangle.dye_the_world.supplementaries.data

import com.possible_triangle.dye_the_world.blockOf
import com.possible_triangle.dye_the_world.extensions.createId
import com.possible_triangle.dye_the_world.extensions.defineUnlocking
import com.possible_triangle.dye_the_world.registrate.dye
import com.possible_triangle.dye_the_world.supplementaries.SUPPLEMENTARIES
import com.tterrag.registrate.builders.BlockBuilder
import com.tterrag.registrate.builders.ItemBuilder
import net.minecraft.core.component.DataComponents
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.ShapedRecipeBuilder.shaped
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.storage.loot.LootPool.lootPool
import net.minecraft.world.level.storage.loot.LootTable.lootTable
import net.minecraft.world.level.storage.loot.entries.LootItem.lootTableItem
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction

fun <T : Block, P> BlockBuilder<T, P>.flagBlockState() =
    blockstate { context, provider ->
        val model = provider.models().getExistingFile(SUPPLEMENTARIES.createId("block/flag"))
        provider.simpleBlock(context.get(), model)
    }

fun <T : Item, P> ItemBuilder<T, P>.flagItemModel() =
    model { context, provider ->
        provider.withExistingParent(context.name, SUPPLEMENTARIES.createId("item/flag_black"))
    }

fun <T : Item, P> ItemBuilder<T, P>.flagRecipe() =
    recipe { context, provider ->
        shaped(RecipeCategory.DECORATIONS, context.get())
            .pattern("###")
            .pattern("###")
            .pattern("|  ")
            .defineUnlocking('#', dye.blockOf("wool"))
            .define('|', Items.STICK)
            .group("flag")
            .save(provider)
    }

fun <T : Block, P> BlockBuilder<T, P>.flagLoot() =
    loot { provider, block ->
        val entry =
            lootTableItem(block)
                .apply(
                    CopyComponentsFunction
                        .copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                        .include(DataComponents.CUSTOM_NAME)
                        .include(DataComponents.ITEM_NAME)
                        .include(DataComponents.HIDE_ADDITIONAL_TOOLTIP)
                        .include(DataComponents.BANNER_PATTERNS),
                )

        val table =
            lootTable().withPool(
                provider.applyExplosionDecay(block, lootPool().add(entry)),
            )

        provider.add(block, table)
    }

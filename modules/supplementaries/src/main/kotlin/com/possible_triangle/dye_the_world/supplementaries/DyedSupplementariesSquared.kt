package com.possible_triangle.dye_the_world.supplementaries

import com.possible_triangle.dye_the_world.extensions.withItem
import com.possible_triangle.dye_the_world.supplementaries.data.candleHolderBlockState
import com.possible_triangle.dye_the_world.supplementaries.data.candleHolderItemModel
import com.possible_triangle.dye_the_world.supplementaries.data.candleHolderLoot
import com.possible_triangle.dye_the_world.supplementaries.data.candleHolderRecipe
import com.possible_triangle.dye_the_world.supplementaries.data.sackBlockstate
import com.possible_triangle.dye_the_world.supplementaries.data.sackItemModel
import com.possible_triangle.dye_the_world.translation
import net.mehvahdjukaar.supplementaries.common.block.blocks.CandleHolderBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.SackBlock
import net.mehvahdjukaar.suppsquared.SuppSquared
import net.minecraft.tags.BlockTags
import net.minecraft.tags.ItemTags
import net.minecraft.util.ColorRGBA
import net.minecraft.world.item.DyeColor
import net.minecraft.world.item.Items

private val DyeColor.rgba get() = ColorRGBA(textColor)

object DyedSupplementariesSquared {
    val SACKS =
        REGISTRATE_SUPPLEMENTARIES_SQUARED.dyed { dye ->
            `object`("sack_$dye")
                .block { SackBlock(dye.rgba, it) }
                .lang("${dye.translation} Sack")
                .sackBlockstate()
                .loot { t, b -> t.add(b, t.createShulkerBoxDrop(b)) }
                .withItem {
                    sackItemModel()
                }.register()
        }

    val GOLD_CANDLE_HOLDERS =
        REGISTRATE_SUPPLEMENTARIES_SQUARED.dyed { dye ->
            `object`("gold_candle_holder_$dye")
                .block { CandleHolderBlock(dye, it, CandleHolderBlock::getDefaultParticleOffsets) }
                .lang("${dye.translation} Gold Candle Holder")
                .tag(SupplementariesTags.Blocks.CANDLE_HOLDERS)
                .tag(BlockTags.GUARDED_BY_PIGLINS)
                .candleHolderBlockState()
                .candleHolderLoot()
                .withItem {
                    tag(SupplementariesTags.Items.CANDLE_HOLDERS)
                    tag(ItemTags.PIGLIN_LOVED)
                    candleHolderItemModel()
                    candleHolderRecipe(SuppSquared.GOLDEN_CANDLE_HOLDERS[null]!!, Items.GOLD_INGOT)
                }.register()
        }
}

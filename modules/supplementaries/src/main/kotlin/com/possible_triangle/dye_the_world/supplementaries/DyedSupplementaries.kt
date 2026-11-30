package com.possible_triangle.dye_the_world.supplementaries

import com.possible_triangle.dye_the_world.data.*
import com.possible_triangle.dye_the_world.extensions.createId
import com.possible_triangle.dye_the_world.extensions.withItem
import com.possible_triangle.dye_the_world.supplementaries.data.*
import com.possible_triangle.dye_the_world.translation
import net.mehvahdjukaar.supplementaries.common.block.blocks.AwningBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.BuntingCeilingBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.BuntingWallBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.CandleHolderBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.FlagBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.PresentBlock
import net.mehvahdjukaar.supplementaries.common.block.blocks.TrappedPresentBlock
import net.mehvahdjukaar.supplementaries.reg.ModRegistry
import net.minecraft.world.item.Items

object DyedSupplementaries {
    val BUNTINGS =
        REGISTRATE_SUPPLEMENTARIES.dyed { dye ->
            `object`("bunting_$dye")
                .block { BuntingCeilingBlock(dye, it) }
                .lang("${dye.translation} Bunting")
                .buntingBlockState()
                .tag(SupplementariesTags.Blocks.BUNTINGS)
                .withItem {
                    tag(SupplementariesTags.Items.BUNTINGS)
                    dyedBuntingItemModel()
                    dyedBuntingRecipe()
                }.register()
        }

    val WALL_BUNTINGS =
        REGISTRATE_SUPPLEMENTARIES.dyed { dye ->
            `object`("bunting_wall_$dye")
                .block { BuntingWallBlock(dye, it) }
                .lang("${dye.translation} Bunting")
                .wallBuntingBlockState()
                .tag(SupplementariesTags.Blocks.BUNTINGS)
                .register()
        }

    val AWNINGS =
        REGISTRATE_SUPPLEMENTARIES.dyed { dye ->
            `object`("awning_$dye")
                .block { AwningBlock(dye, it) }
                .lang("${dye.translation} Awning")
                .tag(SupplementariesTags.Blocks.BOUNCY_BLOCKS)
                .tag(SupplementariesTags.Blocks.AWNINGS)
                .awningBlockstate()
                .withItem {
                    tag(SupplementariesTags.Items.AWNINGS)
                    awningItemModel()
                    awningRecipe()
                }.register()
        }

    val PRESENTS =
        REGISTRATE_SUPPLEMENTARIES.dyed { dye ->
            `object`("present_$dye")
                .block { PresentBlock(dye, it) }
                .lang("${dye.translation} Present")
                .tag(SupplementariesTags.Blocks.PRESENTS)
                .presentBlockstate()
                .withItem {
                    tag(SupplementariesTags.Items.PRESENTS)
                    presentItemModel()
                }.register()
        }

    val TRAPPED_PRESENTS =
        REGISTRATE_SUPPLEMENTARIES.dyed { dye ->
            `object`("trapped_present_$dye")
                .block { TrappedPresentBlock(dye, it) }
                .lang("${dye.translation} Trapped Present")
                .tag(SupplementariesTags.Blocks.TRAPPED_PRESENTS)
                .presentBlockstate()
                .withItem {
                    tag(SupplementariesTags.Items.TRAPPED_PRESENTS)
                    presentItemModel()
                }.register()
        }

    val FLAGS =
        REGISTRATE_SUPPLEMENTARIES.dyed { dye ->
            `object`("flag_$dye")
                .block { FlagBlock(dye, it) }
                .lang("${dye.translation} Flag")
                .tag(SupplementariesTags.Blocks.FLAGS)
                .flagBlockState()
                .flagLoot()
                .withItem {
                    tag(SupplementariesTags.Items.FLAGS)
                    flagItemModel()
                    flagRecipe()
                }.register()
        }

    val CANDLE_HOLDERS =
        REGISTRATE_SUPPLEMENTARIES.dyed { dye ->
            `object`("candle_holder_$dye")
                .block { CandleHolderBlock(dye, it, CandleHolderBlock::getDefaultParticleOffsets) }
                .lang("${dye.translation} Candle Holder")
                .tag(SupplementariesTags.Blocks.CANDLE_HOLDERS)
                .candleHolderBlockState()
                .candleHolderLoot()
                .withItem {
                    tag(SupplementariesTags.Items.CANDLE_HOLDERS)
                    candleHolderItemModel()
                    candleHolderRecipe(ModRegistry.CANDLE_HOLDERS[null]!!, Items.IRON_INGOT)
                }.register()
        }

    init {
        REGISTRATE_SUPPLEMENTARIES.translateBannerPattern(SUPPLEMENTARIES.createId("dragon"), "Dragon Charge")
    }
}

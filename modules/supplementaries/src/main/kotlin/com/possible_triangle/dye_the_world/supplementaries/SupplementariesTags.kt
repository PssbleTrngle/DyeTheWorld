package com.possible_triangle.dye_the_world.supplementaries

import com.possible_triangle.dye_the_world.DyedTags

object SupplementariesTags {
    object Blocks {
        val PRESENTS = DyedTags.BLOCKS.create(SUPPLEMENTARIES, "presents")
        val TRAPPED_PRESENTS = DyedTags.BLOCKS.create(SUPPLEMENTARIES, "trapped_presents")
        val FLAGS = DyedTags.BLOCKS.create(SUPPLEMENTARIES, "flags")
        val CANDLE_HOLDERS = DyedTags.BLOCKS.create(SUPPLEMENTARIES, "candle_holders")
        val AWNINGS = DyedTags.BLOCKS.create(SUPPLEMENTARIES, "awnings")
        val BUNTINGS = DyedTags.BLOCKS.create(SUPPLEMENTARIES, "buntings")
        val BOUNCY_BLOCKS = DyedTags.BLOCKS.create(SUPPLEMENTARIES, "bouncy_blocks")
        val CEILING_BANNERS = DyedTags.BLOCKS.create(AMENDMENTS, "ceiling_banners")
    }

    object Items {
        val PRESENTS = DyedTags.ITEMS.copy(Blocks.PRESENTS)
        val TRAPPED_PRESENTS = DyedTags.ITEMS.copy(Blocks.TRAPPED_PRESENTS)
        val FLAGS = DyedTags.ITEMS.copy(Blocks.FLAGS)
        val CANDLE_HOLDERS = DyedTags.ITEMS.copy(Blocks.CANDLE_HOLDERS)
        val AWNINGS = DyedTags.ITEMS.copy(Blocks.AWNINGS)
        val BUNTINGS = DyedTags.ITEMS.copy(Blocks.BUNTINGS)
    }
}

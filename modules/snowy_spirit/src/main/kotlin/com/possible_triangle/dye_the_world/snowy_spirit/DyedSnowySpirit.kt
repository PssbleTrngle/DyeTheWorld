package com.possible_triangle.dye_the_world.snowy_spirit

import com.possible_triangle.dye_the_world.extensions.noLang
import com.possible_triangle.dye_the_world.extensions.withItem
import com.possible_triangle.dye_the_world.snowy_spirit.data.glowLightsBlockstate
import com.possible_triangle.dye_the_world.snowy_spirit.data.glowLightsRecipe
import com.possible_triangle.dye_the_world.snowy_spirit.data.gumdropBlockstate
import com.possible_triangle.dye_the_world.snowy_spirit.data.gumdropModel
import com.possible_triangle.dye_the_world.snowy_spirit.data.gumdropRecipe
import com.possible_triangle.dye_the_world.snowy_spirit.data.wallGlowLightsBlockstate
import com.possible_triangle.dye_the_world.translation
import net.mehvahdjukaar.snowyspirit.common.block.GlowLightsBlock
import net.mehvahdjukaar.snowyspirit.common.block.GlowLightsWallBlock
import net.mehvahdjukaar.snowyspirit.common.block.GumdropButton
import net.mehvahdjukaar.snowyspirit.common.items.GlowLightsItem
import net.minecraft.world.item.CreativeModeTabs

object DyedSnowySpirit {
    val GLOW_LIGHTS =
        REGISTRATE.dyed { dye ->
            `object`("glow_lights_$dye")
                .block { GlowLightsBlock(dye, it) }
                .glowLightsBlockstate()
                .tag(SnowySpiritTags.Blocks.GLOW_LIGHTS)
                .lang("${dye.translation} Glow Lights")
                .register()
        }

    val WALL_GLOW_LIGHTS =
        REGISTRATE.dyed { dye ->
            `object`("wall_glow_lights_$dye")
                .block { GlowLightsWallBlock(dye, it) }
                .wallGlowLightsBlockstate()
                .tag(SnowySpiritTags.Blocks.GLOW_LIGHTS)
                .noLang()
                .register()
        }

    val GLOW_LIGHTS_ITEMS =
        REGISTRATE.dyed { dye ->
            `object`("glow_lights_$dye")
                .item { GlowLightsItem(GLOW_LIGHTS[dye]!!.get(), WALL_GLOW_LIGHTS[dye]!!.get()) }
                .noLang()
                .tab(CreativeModeTabs.FUNCTIONAL_BLOCKS)
                .glowLightsRecipe()
                .tag(SnowySpiritTags.Items.GLOW_LIGHTS)
                .register()
        }

    val GUMDROPS =
        REGISTRATE.dyed { dye ->
            `object`("gumdrop_$dye")
                .block { GumdropButton(it, dye) }
                .lang("${dye.translation} Gumdrop")
                .gumdropBlockstate()
                .tag(SnowySpiritTags.Blocks.GUMDROPS)
                .withItem {
                    tab(CreativeModeTabs.FUNCTIONAL_BLOCKS)
                    tag(SnowySpiritTags.Items.GUMDROPS)
                    gumdropModel()
                    gumdropRecipe()
                }.register()
        }
}

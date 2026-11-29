package com.possible_triangle.dye_the_world.redomesticate

import com.evandev.redomesticate.content.block.PetBedBlock
import com.evandev.redomesticate.registry.ModBlockEntities
import com.possible_triangle.dye_the_world.DyedTags
import com.possible_triangle.dye_the_world.existingBlockEntity
import com.possible_triangle.dye_the_world.extensions.createId
import com.possible_triangle.dye_the_world.extensions.withItem
import com.possible_triangle.dye_the_world.redomesticate.data.petBedBlockstate
import com.possible_triangle.dye_the_world.redomesticate.data.petBedRecipe
import com.possible_triangle.dye_the_world.translation
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey

object DyedRedomesticate {
    private val TAB =
        ResourceKey.create(Registries.CREATIVE_MODE_TAB, REDOMESTICATE.createId(REDOMESTICATE))

    val PET_BEDS =
        REGISTRATE.dyed { dye ->
            `object`("pet_bed_$dye")
                .block { PetBedBlock(it, dye) }
                .lang("${dye.translation} Pet Bed")
                .petBedBlockstate()
                .existingBlockEntity { ModBlockEntities.PET_BED.get() }
                .withItem {
                    tab(TAB)
                    tag(DyedTags.ITEMS.create(REDOMESTICATE, "pet_beds"))
                    petBedRecipe()
                }.register()
        }
}

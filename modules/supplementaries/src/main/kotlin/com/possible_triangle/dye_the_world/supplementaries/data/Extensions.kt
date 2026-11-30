package com.possible_triangle.dye_the_world.supplementaries.data

import com.possible_triangle.dye_the_world.registrate.dye
import com.tterrag.registrate.builders.AbstractBuilder

internal val AbstractBuilder<*, *, *, *>.type
    get() =
        name.replace("_$dye", "") + "s"

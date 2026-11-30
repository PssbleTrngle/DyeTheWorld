plugins {
    id("com.possible-triangle.neoforge")
    id("module")
}

compat.default {
    id = "snowyspirit"
    versionRange = "[1.21.1-3.2.0,)"
    dataOnly()
}

dependencies {
    api(pack.modrinth.moonlight)
    api(pack.modrinth.snowy.spirit)
}

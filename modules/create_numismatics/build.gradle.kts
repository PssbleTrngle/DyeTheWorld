plugins {
    id("com.possible-triangle.neoforge")
    id("module")
}

compat.default {
    id = "numismatics"
    dataOnly()
}

dependencies {
    api(project(":create"))
    api(libs.create.numismatics) { isTransitive = false }
}

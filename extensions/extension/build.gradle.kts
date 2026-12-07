extension {
    name = "extensions/extension.mpe"
}

android {
    namespace = "ehvn.ext"

    defaultConfig {
        multiDexEnabled = false
    }
}

configurations.configureEach {
    if (name == "implementation" || name.endsWith("CompileClasspath") || name.endsWith("RuntimeClasspath")) {
        exclude(group = "org.jetbrains.kotlin", module = "kotlin-stdlib")
    }
}
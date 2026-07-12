plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
}

android {
    namespace = "fr.mbds.dijaben123.mealcompanion.data"
    compileSdk = 34

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    api(project(":shared"))
    // implementation et pas api : :app ne doit pas voir :api ni :persistence
    // par transitivité, seulement le contrat MealRepository de :shared.
    implementation(project(":api"))
    implementation(project(":persistence"))

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
}

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.dependencyManagement)

}

dependencies {
    implementation(project(":commons-spring"))
    implementation(project(":domain"))
    implementation(libs.springBootStarterDataJpa)
    implementation(libs.springBootStarterWeb)
    implementation(libs.springdocOpenapiStarterWebmvcUi)
    testImplementation(libs.springBootStarterTest)
    testImplementation(libs.testcontainersJunitJupiter)
    testImplementation(libs.testcontainersPostgresql)
    testImplementation(libs.postgresql)
    testImplementation(libs.springBootTestcontainers)
    testImplementation(kotlin("test"))
}


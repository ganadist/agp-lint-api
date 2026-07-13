plugins {
    id("org.jetbrains.kotlin.jvm")
    id("maven-publish")
}

val lintVersion = "32.3.0-rc02"

group = "com.android.tools.lint"
version = lintVersion

dependencies {
    api("com.android.tools.lint:lint-api:$lintVersion")
    api("com.android.tools.lint:lint-checks:$lintVersion")
    implementation("com.android.tools.external.com-intellij:intellij-core:$lintVersion")
    implementation("com.android.tools.external.com-intellij:kotlin-compiler:$lintVersion")
    implementation("com.android.tools.external.org-jetbrains:uast:$lintVersion")
    implementation("com.android.tools.analytics-library:protos:$lintVersion")
    implementation("com.android.tools.analytics-library:shared:$lintVersion")
    implementation("com.android.tools.analytics-library:tracker:$lintVersion")
    implementation("com.android.tools.build:manifest-merger:$lintVersion")
    implementation("com.android.tools:common:$lintVersion")
    implementation("com.android.tools.layoutlib:layoutlib-api:$lintVersion")
    implementation("com.android.tools:sdk-common:$lintVersion")
    implementation("com.android.tools:sdklib:$lintVersion")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("com.google.guava:guava:33.4.0-jre")
    implementation("org.jetbrains.kotlin:kotlin-reflect:2.2.10")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.2.10")

    //compileOnly("org.gradle.kotlin:gradle-kotlin-dsl-plugins:6.5.7")
    compileOnly("org.apache.groovy:groovy:4.0.29")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}

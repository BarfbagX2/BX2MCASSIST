plugins {
    id 'eclipse'
    id 'idea'
    id 'net.minecraftforge.gradle' version '[6.0,6.2)'
}

version = '1.0.0'
group = 'com.example.actionrpgqol'

base {
    archivesName = 'actionrpgqol'
}

java.toolchain.languageVersion = JavaLanguageVersion.of(17)

println "Using Forge Mod Gradle version: ${net.minecraftforge.gradle.common.util.MinecraftForgeVersion.gradleVersion}"

minecraft {
    mappings channel: 'official', version: '1.20.1'

    runs {
        client {
            workingDirectory project.file('run')
            property 'forge.logging.markers', 'REGISTRIES'
            property 'forge.logging.console.level', 'debug'
            mods {
                actionrpgqol {
                    source sourceSets.main
                }
            }
        }
    }
}

sourceSets.main.resources { srcDir 'src/main/resources' }

repositories {
    mavenCentral()
}

dependencies {
    minecraft 'net.minecraftforge:forge:1.20.1-47.3.0'
}

tasks.named('processResources', ProcessResources).configure {
    var replaceProperties = [
            minecraft_version: '1.20.1',
            forge_version     : '47.3.0',
            mod_id            : 'actionrpgqol',
            mod_name          : 'Action RPG QoL',
            mod_version       : project.version,
    ]
    inputs.properties replaceProperties
    filesMatching(['META-INF/mods.toml']) {
        expand replaceProperties
    }
}

jar {
    manifest {
        attributes([
                'Specification-Title'   : 'actionrpgqol',
                'Specification-Vendor'  : 'example',
                'Specification-Version' : '1',
                'Implementation-Title'  : project.name,
                'Implementation-Version': project.jar.archiveVersion,
                'Implementation-Vendor' : 'example'
        ])
    }
}

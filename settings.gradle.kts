// Define onde o Gradle deve procurar por PLUGINS
pluginManagement {
    repositories {
        google()
        mavenCentral() // <-- ADICIONE ESTA LINHA
        gradlePluginPortal()
        // O repositório abaixo é para as dependências, não para o plugin em si,
        // mas pode ser mantido aqui por consistência.
        maven("https://androidx.dev/storage/compose-compiler/repository/")
    }
}

// Define onde o Gradle deve procurar por DEPENDÊNCIAS (bibliotecas)
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // A dependência do Glance também pode precisar deste repositório aqui
        maven("https://androidx.dev/storage/compose-compiler/repository/")
    }
}

// Configurações do projeto
rootProject.name = "BotUber"
include(":app")

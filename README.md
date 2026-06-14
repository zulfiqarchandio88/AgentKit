# AgentKit

AgentKit is a modular Android library designed to simplify the integration of AI agents into your mobile applications. It provides a flexible architecture for connecting different AI providers (like Google Gemini and OpenAI) and includes a ready-to-use Jetpack Compose UI.

## Features

-   **Modular Design**: Separate modules for core logic, specific AI providers, and UI components.
-   **AI Providers**: Built-in support for Google Gemini and OpenAI.
-   **Jetpack Compose UI**: Pre-built chat components including message bubbles, typing indicators, and auto-scrolling lists.
-   **Easy Integration**: Publishable via JitPack for simple dependency management.

## Project Structure

-   `:agentkit-core`: Core interfaces, models, and base classes for chat sessions and agents.
-   `:agentkit-gemini`: Implementation of the Gemini AI provider using Google's Generative AI APIs.
-   `:agentkit-openai`: Implementation of the OpenAI provider (Ready for configuration).
-   `:agentkit-ui-compose`: High-level chat UI components built with Jetpack Compose and Material 3.
-   `:app`: A sample application demonstrating how to use AgentKit.

## Getting Started

### Installation

Add the JitPack repository to your `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        maven { url = uri("https://jitpack.io") }
    }
}
```

Add the dependencies to your module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.zulfiqarchandio88.AgentKit:agentkit-core:1.0.0")
    implementation("com.github.zulfiqarchandio88.AgentKit:agentkit-openai:1.0.0")
    implementation("com.github.zulfiqarchandio88.AgentKit:agentkit-gemini:1.0.0")
    implementation("com.github.zulfiqarchandio88.AgentKit:agentkit-ui-compose:1.0.0")
}
```

### Basic Usage

1.  **Initialize the Provider**:
    ```kotlin
    val config = GeminiConfig(apiKey = "YOUR_API_KEY", model = "gemini-pro")
    val provider = GeminiNetworkModule.createProvider(config)
    val agent = Agent(provider)
    ```

2.  **Use the UI Component**:
    ```kotlin
    val viewModel = AgentViewModel(agent)
    
    AgentScreen(viewModel = viewModel)
    ```

## Publishing to JitPack

This project is configured for JitPack. To publish a new version:
1. Push your changes to GitHub.
2. Create a new release or tag (e.g., `v1.0.0`).
3. Visit [jitpack.io](https://jitpack.io/p/zulfiqarchandio88/AgentKit) to check the build status.

## License

```
Copyright 2025 Zulfiqar Ali

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0
```

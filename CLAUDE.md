# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

- **Build**: `./gradlew build`
- **Run tests**: `./gradlew test`
- **Clean**: `./gradlew clean`
- **Run specific module tests**: `./gradlew :core:test`

## Project Architecture

This is a Redux implementation in Kotlin using a functional programming approach with Flow-based reactive state management.

### Core Components

- **Store**: Central state container using Kotlin StateFlow for reactive updates. The DefaultStore implementation includes concurrency protection against re-entrant dispatches.
- **Reducer**: Type alias for pure functions `(S, A) -> S` that transform state based on actions.
- **Middleware**: Composable action processing pipeline. Middleware functions receive dispatcher and state provider access and are composed in reverse order during store creation.
- **Dispatcher/StateProvider**: Function types for action dispatch and state access within middleware.

### Key Implementation Details

- Uses Kotlin coroutines Flow for state management with MutableStateFlow/StateFlow
- Includes Flow extension `scan()` for transforming action streams into state streams
- Middleware composition uses fold with reversed order for proper pipeline execution
- Depth tracking prevents concurrent/re-entrant action dispatches

### Module Structure

- **core/**: Main Redux implementation (`com.hundaol.redux.core` package)
- **buildSrc/**: Gradle convention plugins with Kotlin JVM toolchain 24
- Uses Kotest framework for testing with JUnit Platform execution
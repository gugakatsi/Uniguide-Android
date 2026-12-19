# Dev

[![Build Status](https://travis-ci.com/gugakatsi/Uniguide-Android.svg?token=gTpQ4SyfQi72Qiedm4sr&branch=refactor-mvp)](https://travis-ci.com/gugakatsi/Uniguide-Android)

# UniGuide — Android (2018)

UniGuide is a native Android university discovery and admissions platform designed to help Georgian students explore academic programs, universities, admission requirements, and historical admission scores.

I originally developed this application in 2018 as one of my early mobile engineering projects. The application was built using Kotlin and native Android technologies, with an emphasis on separation of concerns, testability, and offline data access.

## Features

- Subject-based university program discovery
- Faculty search and advanced filtering
- University profiles and academic programs
- Detailed faculty and admission requirements
- Admission score comparison
- Persistent favorites
- Recent search history
- Local university and faculty database
- Educational information about national examinations
- Interactive onboarding
- Georgian-language user interface

## Architecture

The application follows the Model–View–Presenter (MVP) architectural pattern, separating presentation logic, user interface components, and data access.

The architecture includes:

- Presenters responsible for presentation and application logic
- View interfaces separating presenters from Android UI implementations
- Local and remote data interactors
- Domain-specific data models
- Reusable base activities, fragments, and presenters
- Reusable RecyclerView adapters and UI components
- Local database and preference management
- Presenter-level unit tests

## Technology Stack

- Kotlin 1.2
- Native Android SDK
- Android Support Library
- XML layouts
- MVP architecture
- Realm Database
- Firebase Realtime Database
- SharedPreferences
- Glide
- Crashlytics
- LeakCanary
- JUnit
- Mockito
- Gradle
- Travis CI

## Original Build Configuration

| Property | Value |
|---|---|
| Application version | 1.0.22 |
| Minimum Android SDK | 15 |
| Target Android SDK | 28 |
| Kotlin version | 1.2.51 |
| Android Gradle Plugin | 3.2.0 |

## Testing

The project includes unit tests covering several application presenters, including:

- Faculty search
- Faculty details
- Favorites
- Subject selection
- Admission score comparison
- University profiles

## Project Status

This repository is preserved as a historical snapshot of my early work in native Android development and software architecture.

The original implementation, architectural decisions, and technology stack have intentionally been retained.

Dependencies and build tooling are outdated, and some external services may no longer be available. Building the application with modern Android development tools may require additional configuration.

This project is archived and is not actively maintained.

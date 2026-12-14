# MyHealthStatus

![Readylytics Logo](docs/assets/img/logo_slogan.png)

[![CI](https://github.com/workbydivyanshu/MyHealthStatus/actions/workflows/ci.yml/badge.svg)](https://github.com/workbydivyanshu/MyHealthStatus/actions/workflows/ci.yml)
[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

Readylytics is an offline-first Android app that turns health data from Android **Health Connect** into daily readiness, recovery, and training load scores (Sleep, Readiness, Strain, and more). Know your readiness, balance your training load, and optimize recovery with sleep, HRV, resting heart rate, strain, and training analytics — calculated locally on your device.

## About this fork

This repository is a continuation of the original [Readylytics](https://github.com/gregorlauritz/MyHealthStatus) project by **GregorLauritz** and its contributors. The original app — its architecture, scoring engine, Health Connect ingestion, and offline-first design — was created and developed upstream, and this fork builds on that work.

This fork is maintained by [Divyanshu](https://github.com/workbydivyanshu), who took the original app and is developing it further in a new direction, starting with a full interface redesign: quiet neutral card surfaces with status shown as a small dot and a single accent in the score gauges, plain delta text instead of pills, calmer copy and type weights, and no looping motion on historical data.

All credit for the original application and its development remains with GregorLauritz and the upstream contributors. Upstream: <https://github.com/gregorlauritz/MyHealthStatus>

## Key Features

- **Health Connect ingestion:** locally imports sleep, heart rate, HRV, and exercise data.
- **Offline-first scoring:** all physiological calculations run locally in Kotlin, without network calls.
- **Material 3 UI:** native Jetpack Compose components, dynamic color theming, and charts powered by Vico.
- **Secure backups:** local, user-controlled encrypted backups.

For full details and user guides, please visit [readylytics.com](https://readylytics.com) or explore the local [docs/](docs/) directory.

## Getting Started

### Prerequisites

- Android 8.0 (API 26) or higher
- Android Health Connect configured on-device
- Android Studio (latest stable version)

### Quick Setup

1. **Clone this repository:**

   ```bash
   git clone https://github.com/workbydivyanshu/MyHealthStatus.git
   cd MyHealthStatus
   ```

2. **Open in Android Studio** and sync the project dependencies.
3. **Build & install:**

   ```bash
   ./gradlew installDebug
   ```

## Development & Documentation

- [Architecture & Data Flow Details](internal-docs/DATA_FLOW.md)
- [Release Signing Setup](internal-docs/RELEASE_SIGNING.md)
- [Privacy Policy](docs/privacy.md)

## Note on AI-Assisted Development

The original application was developed with the assistance of AI. While thoroughly reviewed, both AI and human developers can make errors. This fork continues that approach: changes are reviewed, built, and tested before landing, but if you spot a bug, please open an issue.

## License

Licensed under the Apache License, Version 2.0. See [LICENSE](LICENSE). Copyright remains with the original authors; this fork is distributed under the same license.

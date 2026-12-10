# Temperature Converter (Android)

[![CI](https://github.com/Ashutosh-Gupta84/Temperature-Converter/actions/workflows/ci.yml/badge.svg)](https://github.com/Ashutosh-Gupta84/Temperature-Converter/actions/workflows/ci.yml)
[![Release](https://img.shields.io/github/v/release/Ashutosh-Gupta84/Temperature-Converter)](https://github.com/Ashutosh-Gupta84/Temperature-Converter/releases/latest)

An Android app that converts temperatures between **Celsius, Fahrenheit and Kelvin** as you type. It is built with Material 3 and supports light and dark mode.

<p>
  <img src="docs/screenshots/light.png" alt="Light mode" width="260">
  &nbsp;&nbsp;
  <img src="docs/screenshots/dark.png" alt="Dark mode" width="260">
</p>

## Download

The latest APK is on the [Releases page](https://github.com/Ashutosh-Gupta84/Temperature-Converter/releases/latest). It runs on Android 8.0 (API 26) and newer.

## Features

- **Three scales:** convert from Celsius, Fahrenheit or Kelvin to the other two.
- **Live conversion:** results update as you type, so there is no Convert button.
- **Quick picks:** one tap for freezing (0 °C), body temperature (37 °C), boiling (100 °C) or absolute zero.
- **Shows the formula** used for each result.
- **Input checks:** empty input, invalid numbers and values below absolute zero show a message instead of a result.
- **Material 3 design:** light and dark themes, edge-to-edge layout and an adaptive thermometer icon.

## Tech

| | |
|---|---|
| Language | Java 17 |
| Android | compileSdk / targetSdk 37, minSdk 26 |
| Build | Gradle 9.9, Android Gradle Plugin 9.5, version catalog |
| UI | Material Components 1.14 (Material 3), AndroidX |
| Tests | JUnit unit tests, Espresso UI tests on an emulator |
| CI/CD | GitHub Actions: unit tests, lint, debug and release builds, emulator UI tests. A tag builds a release APK. |

## Run it

1. Open the project in **Android Studio**.
2. Let Gradle sync.
3. Run it on an emulator or a connected phone.

From the command line:

```bash
./gradlew assembleDebug          # builds app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest      # unit tests
./gradlew connectedDebugAndroidTest   # UI tests (needs a running emulator or device)
```

## Formulas

| From → To | Formula |
|---|---|
| °C → °F | °F = °C × 9/5 + 32 |
| °F → °C | °C = (°F − 32) × 5/9 |
| °C → K | K = °C + 273.15 |
| K → °C | °C = K − 273.15 |
| °F → K | K = (°F − 32) × 5/9 + 273.15 |
| K → °F | °F = (K − 273.15) × 9/5 + 32 |

## Project structure

```
app/src/main/java/com/ashutosh/temperatureconverter/
├── MainActivity.java          # UI: input, scale toggle, quick picks, results
└── TemperatureConverter.java  # conversion logic and formulas (no Android code)
app/src/test/...               # unit tests for the conversion logic
app/src/androidTest/...        # Espresso UI tests
```

## License

[MIT](LICENSE)

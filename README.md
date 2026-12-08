# Temperature Converter (Android)

[![CI](https://github.com/Ashutosh-Gupta84/Temperature-Converter/actions/workflows/ci.yml/badge.svg)](https://github.com/Ashutosh-Gupta84/Temperature-Converter/actions/workflows/ci.yml)

A simple Android app that converts temperatures between **Celsius and Fahrenheit**.

## Features

- Celsius → Fahrenheit and Fahrenheit → Celsius
- Accepts decimals and negative numbers
- Shows an error message for empty or invalid input, so the app doesn't crash
- Results are rounded to 2 decimal places and show the unit (°C / °F)
- Unit-tested conversion formulas

## Tech

Java · Android SDK (min 24, target 33) · Android Gradle Plugin 7.4 · JUnit

## Run it

1. Open the project folder in **Android Studio**.
2. Let Gradle sync.
3. Run on an emulator or a connected phone.

To run the unit tests:

```bash
./gradlew test
```

## Formulas

- °F = °C × 9/5 + 32
- °C = (°F − 32) × 5/9

## License

[MIT](LICENSE)

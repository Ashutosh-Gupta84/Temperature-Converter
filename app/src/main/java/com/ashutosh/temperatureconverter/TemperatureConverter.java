package com.ashutosh.temperatureconverter;

/** Pure conversion formulas, kept separate from the UI so they can be unit tested. */
public final class TemperatureConverter {

    /** Absolute zero in Celsius: nothing can be colder. */
    public static final double ABSOLUTE_ZERO_CELSIUS = -273.15;

    public enum Scale {
        CELSIUS("Celsius", "°C"),
        FAHRENHEIT("Fahrenheit", "°F"),
        KELVIN("Kelvin", "K");

        private final String label;
        private final String symbol;

        Scale(String label, String symbol) {
            this.label = label;
            this.symbol = symbol;
        }

        public String label() {
            return label;
        }

        public String symbol() {
            return symbol;
        }

        /** The two other scales, in a fixed order. */
        public Scale[] others() {
            return switch (this) {
                case CELSIUS -> new Scale[]{FAHRENHEIT, KELVIN};
                case FAHRENHEIT -> new Scale[]{CELSIUS, KELVIN};
                case KELVIN -> new Scale[]{CELSIUS, FAHRENHEIT};
            };
        }
    }

    private TemperatureConverter() {
    }

    public static double convert(double value, Scale from, Scale to) {
        double celsius = switch (from) {
            case CELSIUS -> value;
            case FAHRENHEIT -> (value - 32) * 5 / 9;
            case KELVIN -> value + ABSOLUTE_ZERO_CELSIUS;
        };
        return switch (to) {
            case CELSIUS -> celsius;
            case FAHRENHEIT -> celsius * 9 / 5 + 32;
            case KELVIN -> celsius - ABSOLUTE_ZERO_CELSIUS;
        };
    }

    /** The formula for converting from one scale to another, for display. */
    public static String formula(Scale from, Scale to) {
        return switch (from) {
            case CELSIUS -> to == Scale.FAHRENHEIT ? "°F = °C × 9/5 + 32" : "K = °C + 273.15";
            case FAHRENHEIT -> to == Scale.CELSIUS ? "°C = (°F − 32) × 5/9" : "K = (°F − 32) × 5/9 + 273.15";
            case KELVIN -> to == Scale.CELSIUS ? "°C = K − 273.15" : "°F = (K − 273.15) × 9/5 + 32";
        };
    }

    /** True if the temperature is colder than absolute zero (0 K), which is physically impossible. */
    public static boolean isBelowAbsoluteZero(double value, Scale scale) {
        return convert(value, scale, Scale.KELVIN) < -1e-9;
    }
}

package com.example.temperatureconvertar;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ExampleUnitTest {

    private static final double DELTA = 1e-9;

    @Test
    public void freezingPoint() {
        assertEquals(32.0, TemperatureConverter.celsiusToFahrenheit(0), DELTA);
        assertEquals(0.0, TemperatureConverter.fahrenheitToCelsius(32), DELTA);
    }

    @Test
    public void boilingPoint() {
        assertEquals(212.0, TemperatureConverter.celsiusToFahrenheit(100), DELTA);
        assertEquals(100.0, TemperatureConverter.fahrenheitToCelsius(212), DELTA);
    }

    @Test
    public void minusFortyIsTheSameInBothScales() {
        assertEquals(-40.0, TemperatureConverter.celsiusToFahrenheit(-40), DELTA);
        assertEquals(-40.0, TemperatureConverter.fahrenheitToCelsius(-40), DELTA);
    }
}

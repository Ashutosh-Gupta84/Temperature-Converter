package com.ashutosh.temperatureconverter;

import static com.ashutosh.temperatureconverter.TemperatureConverter.Scale.CELSIUS;
import static com.ashutosh.temperatureconverter.TemperatureConverter.Scale.FAHRENHEIT;
import static com.ashutosh.temperatureconverter.TemperatureConverter.Scale.KELVIN;
import static com.ashutosh.temperatureconverter.TemperatureConverter.convert;
import static com.ashutosh.temperatureconverter.TemperatureConverter.formula;
import static com.ashutosh.temperatureconverter.TemperatureConverter.isBelowAbsoluteZero;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.ashutosh.temperatureconverter.TemperatureConverter.Scale;

import org.junit.Test;

public class TemperatureConverterTest {

    private static final double DELTA = 1e-9;

    @Test
    public void freezingPointOfWater() {
        assertEquals(32.0, convert(0, CELSIUS, FAHRENHEIT), DELTA);
        assertEquals(273.15, convert(0, CELSIUS, KELVIN), DELTA);
        assertEquals(0.0, convert(32, FAHRENHEIT, CELSIUS), DELTA);
        assertEquals(0.0, convert(273.15, KELVIN, CELSIUS), DELTA);
    }

    @Test
    public void boilingPointOfWater() {
        assertEquals(212.0, convert(100, CELSIUS, FAHRENHEIT), DELTA);
        assertEquals(373.15, convert(100, CELSIUS, KELVIN), DELTA);
        assertEquals(373.15, convert(212, FAHRENHEIT, KELVIN), DELTA);
        assertEquals(212.0, convert(373.15, KELVIN, FAHRENHEIT), DELTA);
    }

    @Test
    public void minusFortyIsTheSameInCelsiusAndFahrenheit() {
        assertEquals(-40.0, convert(-40, CELSIUS, FAHRENHEIT), DELTA);
        assertEquals(-40.0, convert(-40, FAHRENHEIT, CELSIUS), DELTA);
    }

    @Test
    public void absoluteZero() {
        assertEquals(-459.67, convert(0, KELVIN, FAHRENHEIT), DELTA);
        assertEquals(-273.15, convert(0, KELVIN, CELSIUS), DELTA);
    }

    @Test
    public void convertingToTheSameScaleChangesNothing() {
        for (Scale scale : Scale.values()) {
            assertEquals(98.6, convert(98.6, scale, scale), DELTA);
        }
    }

    @Test
    public void roundTripsAreLossless() {
        for (Scale from : Scale.values()) {
            for (Scale to : Scale.values()) {
                assertEquals(from + "->" + to, 451.0, convert(convert(451, from, to), to, from), 1e-9);
            }
        }
    }

    @Test
    public void detectsTemperaturesBelowAbsoluteZero() {
        assertTrue(isBelowAbsoluteZero(-1, KELVIN));
        assertTrue(isBelowAbsoluteZero(-274, CELSIUS));
        assertTrue(isBelowAbsoluteZero(-460, FAHRENHEIT));
        assertFalse(isBelowAbsoluteZero(0, KELVIN));
        assertFalse(isBelowAbsoluteZero(-273.15, CELSIUS));
        assertFalse(isBelowAbsoluteZero(-459.67, FAHRENHEIT));
    }

    @Test
    public void othersListsTheTwoRemainingScales() {
        assertArrayEquals(new Scale[]{FAHRENHEIT, KELVIN}, CELSIUS.others());
        assertArrayEquals(new Scale[]{CELSIUS, KELVIN}, FAHRENHEIT.others());
        assertArrayEquals(new Scale[]{CELSIUS, FAHRENHEIT}, KELVIN.others());
    }

    @Test
    public void everyConversionHasAFormula() {
        assertEquals("°F = °C × 9/5 + 32", formula(CELSIUS, FAHRENHEIT));
        for (Scale from : Scale.values()) {
            for (Scale to : from.others()) {
                assertTrue(formula(from, to).startsWith(to.symbol() + " = "));
            }
        }
    }
}

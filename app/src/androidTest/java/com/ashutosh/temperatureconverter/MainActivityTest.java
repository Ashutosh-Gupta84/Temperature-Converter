package com.ashutosh.temperatureconverter;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/** UI tests that run on an emulator. */
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> rule = new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void convertsCelsiusAsYouType() {
        onView(withId(R.id.input)).perform(replaceText("100"), closeSoftKeyboard());
        onView(withId(R.id.resultValue1)).check(matches(withText("212.00 °F")));
        onView(withId(R.id.resultValue2)).check(matches(withText("373.15 K")));
    }

    @Test
    public void switchingScaleReconvertsTheSameNumber() {
        onView(withId(R.id.input)).perform(replaceText("212"), closeSoftKeyboard());
        onView(withId(R.id.btnFahrenheit)).perform(click());
        onView(withId(R.id.resultLabel1)).check(matches(withText("Celsius")));
        onView(withId(R.id.resultValue1)).check(matches(withText("100.00 °C")));
    }

    @Test
    public void rejectsTemperaturesBelowAbsoluteZero() {
        onView(withId(R.id.btnKelvin)).perform(click());
        onView(withId(R.id.input)).perform(replaceText("-5"), closeSoftKeyboard());
        onView(withId(R.id.resultValue1)).check(matches(withText("—")));
    }

    @Test
    public void quickPickFillsBodyTemperature() {
        onView(withId(R.id.chipBody)).perform(scrollTo(), click());
        onView(withId(R.id.resultValue1)).check(matches(withText("98.60 °F")));
    }
}

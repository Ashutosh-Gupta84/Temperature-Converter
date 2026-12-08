package com.example.temperatureconvertar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputTemperature;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputTemperature = findViewById(R.id.enterTeam);
        result = findViewById(R.id.result);
        Button celsiusToFahrenheit = findViewById(R.id.button);
        Button fahrenheitToCelsius = findViewById(R.id.button2);

        celsiusToFahrenheit.setOnClickListener(view -> {
            Double celsius = readInput();
            if (celsius != null) {
                showResult(TemperatureConverter.celsiusToFahrenheit(celsius), "°F");
            }
        });

        fahrenheitToCelsius.setOnClickListener(view -> {
            Double fahrenheit = readInput();
            if (fahrenheit != null) {
                showResult(TemperatureConverter.fahrenheitToCelsius(fahrenheit), "°C");
            }
        });
    }

    /** Returns the typed number, or null (and shows an error) if the input is empty or invalid. */
    private Double readInput() {
        String text = inputTemperature.getText().toString().trim();
        if (text.isEmpty()) {
            inputTemperature.setError(getString(R.string.error_empty));
            return null;
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            inputTemperature.setError(getString(R.string.error_invalid));
            return null;
        }
    }

    private void showResult(double value, String unit) {
        result.setText(String.format(Locale.getDefault(), "%.2f %s", value, unit));
    }
}

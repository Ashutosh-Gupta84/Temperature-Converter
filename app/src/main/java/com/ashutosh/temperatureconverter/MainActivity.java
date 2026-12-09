package com.ashutosh.temperatureconverter;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ashutosh.temperatureconverter.TemperatureConverter.Scale;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Locale;

/** Converts between Celsius, Fahrenheit and Kelvin as you type. */
public class MainActivity extends AppCompatActivity {

    private static final String EMPTY_RESULT = "—";

    private TextInputLayout inputLayout;
    private TextInputEditText input;
    private MaterialButtonToggleGroup scaleGroup;
    private TextView resultLabel1, resultValue1, resultLabel2, resultValue2, formulas;
    private Scale from = Scale.CELSIUS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        inputLayout = findViewById(R.id.inputLayout);
        input = findViewById(R.id.input);
        scaleGroup = findViewById(R.id.scaleGroup);
        resultLabel1 = findViewById(R.id.resultLabel1);
        resultValue1 = findViewById(R.id.resultValue1);
        resultLabel2 = findViewById(R.id.resultLabel2);
        resultValue2 = findViewById(R.id.resultValue2);
        formulas = findViewById(R.id.formulas);

        scaleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                from = scaleFor(checkedId);
                update();
            }
        });
        input.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { }
            @Override public void afterTextChanged(Editable s) { update(); }
        });

        preset(R.id.chipFreezing, 0);
        preset(R.id.chipBody, 37);
        preset(R.id.chipBoiling, 100);
        preset(R.id.chipAbsoluteZero, TemperatureConverter.ABSOLUTE_ZERO_CELSIUS);

        from = scaleFor(scaleGroup.getCheckedButtonId());
        update();
    }

    /** A quick-pick chip fills in a Celsius value. */
    private void preset(int chipId, double celsius) {
        Chip chip = findViewById(chipId);
        chip.setOnClickListener(v -> {
            scaleGroup.check(R.id.btnCelsius);
            String text = celsius == Math.rint(celsius) ? String.valueOf((long) celsius) : String.valueOf(celsius);
            input.setText(text);
            input.setSelection(text.length());
        });
    }

    private static Scale scaleFor(int buttonId) {
        if (buttonId == R.id.btnFahrenheit) {
            return Scale.FAHRENHEIT;
        }
        if (buttonId == R.id.btnKelvin) {
            return Scale.KELVIN;
        }
        return Scale.CELSIUS;
    }

    private void update() {
        inputLayout.setSuffixText(from.symbol());
        Scale[] others = from.others();
        resultLabel1.setText(others[0].label());
        resultLabel2.setText(others[1].label());
        formulas.setText(TemperatureConverter.formula(from, others[0]) + "\n" + TemperatureConverter.formula(from, others[1]));

        String text = input.getText() == null ? "" : input.getText().toString().trim();
        if (text.isEmpty() || text.equals("-") || text.equals(".") || text.equals("-.")) {
            showEmpty(null);
            return;
        }
        double value;
        try {
            value = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            showEmpty(getString(R.string.error_invalid));
            return;
        }
        if (TemperatureConverter.isBelowAbsoluteZero(value, from)) {
            showEmpty(getString(R.string.error_absolute_zero));
            return;
        }
        inputLayout.setError(null);
        resultValue1.setText(format(TemperatureConverter.convert(value, from, others[0]), others[0]));
        resultValue2.setText(format(TemperatureConverter.convert(value, from, others[1]), others[1]));
    }

    private void showEmpty(String error) {
        inputLayout.setError(error);
        resultValue1.setText(EMPTY_RESULT);
        resultValue2.setText(EMPTY_RESULT);
    }

    private static String format(double value, Scale scale) {
        double rounded = Math.abs(value) < 0.005 ? 0 : value; // avoid "-0.00"
        return String.format(Locale.US, "%.2f %s", rounded, scale.symbol());
    }
}

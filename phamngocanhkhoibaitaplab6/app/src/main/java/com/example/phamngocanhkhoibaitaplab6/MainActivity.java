package com.example.phamngocanhkhoibaitaplab6;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#,##0.####");

    private final List<Unit> units = Arrays.asList(
            new Unit("Hải lý", 1852d),
            new Unit("Dặm", 1609.344d),
            new Unit("Kilometer", 1000d),
            new Unit("Lý", 91.44d),
            new Unit("Met", 1d),
            new Unit("Yard", 0.9144d),
            new Unit("Foot", 0.3048d),
            new Unit("Inch", 0.0254d)
    );

    private EditText inputValue;
    private Spinner unitSpinner;
    private SimpleAdapter resultAdapter;
    private final List<Map<String, String>> resultData = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupViews();
        setupSpinner();
        setupListeners();
    }

    private void setupViews() {
        inputValue = findViewById(R.id.inputValue);
        unitSpinner = findViewById(R.id.unitSpinner);
        ListView resultList = findViewById(R.id.resultList);

        resultAdapter = new SimpleAdapter(
                this,
                resultData,
                android.R.layout.simple_list_item_2,
                new String[]{"value", "unit"},
                new int[]{android.R.id.text1, android.R.id.text2}
        );
        resultList.setAdapter(resultAdapter);
    }

    private void setupSpinner() {
        List<String> unitNames = new ArrayList<>();
        for (Unit unit : units) {
            unitNames.add(unit.displayName);
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                unitNames
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unitSpinner.setAdapter(spinnerAdapter);

        // Default selection is "Dặm" to match the sample screenshot if available.
        int defaultIndex = Math.max(unitNames.indexOf("Dặm"), 0);
        unitSpinner.setSelection(defaultIndex);
    }

    private void setupListeners() {
        unitSpinner.setOnItemSelectedListener(new SimpleItemSelectedListener(this::updateConvertedValues));

        inputValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No-op
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // No-op
            }

            @Override
            public void afterTextChanged(Editable s) {
                updateConvertedValues();
            }
        });
    }

    private void updateConvertedValues() {
        String text = inputValue.getText().toString().trim();
        if (text.isEmpty()) {
            resultData.clear();
            resultAdapter.notifyDataSetChanged();
            return;
        }

        double input;
        try {
            input = Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            inputValue.setError(getString(R.string.hint_input_value));
            return;
        }

        int selectedIndex = unitSpinner.getSelectedItemPosition();
        Unit fromUnit = units.get(selectedIndex);
        double meters = input * fromUnit.toMeters;

        resultData.clear();
        for (Unit unit : units) {
            double converted = meters / unit.toMeters;
            Map<String, String> row = new HashMap<>();
            row.put("value", DECIMAL_FORMAT.format(converted));
            row.put("unit", unit.displayName);
            resultData.add(row);
        }
        resultAdapter.notifyDataSetChanged();
    }

    private static class Unit {
        final String displayName;
        final double toMeters;

        Unit(String displayName, double toMeters) {
            this.displayName = displayName;
            this.toMeters = toMeters;
        }
    }

    private static class SimpleItemSelectedListener implements android.widget.AdapterView.OnItemSelectedListener {

        private final Runnable callback;

        SimpleItemSelectedListener(Runnable callback) {
            this.callback = callback;
        }

        @Override
        public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
            callback.run();
        }

        @Override
        public void onNothingSelected(android.widget.AdapterView<?> parent) {
            // No-op
        }
    }
}
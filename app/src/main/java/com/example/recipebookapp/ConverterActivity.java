package com.example.recipebookapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class ConverterActivity extends AppCompatActivity {

    private Spinner productSpinner;
    private Spinner unitSpinner;
    private EditText quantityInput;
    private Spinner resultUnitSpinner;
    private TextView resultText;

    private static final Map<String, Map<String, Double>> conversionTable = new HashMap<>();
    static {
        Map<String, Double> wheatFlour = new HashMap<>();
        wheatFlour.put("cup", 170.0);
        wheatFlour.put("tablespoon", 10.0);
        wheatFlour.put("teaspoon", 3.3);
        conversionTable.put("Wheat flour", wheatFlour);

        Map<String, Double> potatoFlour = new HashMap<>();
        potatoFlour.put("cup", 180.0);
        potatoFlour.put("tablespoon", 11.0);
        potatoFlour.put("teaspoon", 3.7);
        conversionTable.put("Potato flour", potatoFlour);

        Map<String, Double> ryeFlour = new HashMap<>();
        ryeFlour.put("cup", 136.0);
        ryeFlour.put("tablespoon", 8.0);
        ryeFlour.put("teaspoon", 2.7);
        conversionTable.put("Rye flour", ryeFlour);

        Map<String, Double> sugar = new HashMap<>();
        sugar.put("cup", 220.0);
        sugar.put("tablespoon", 13.0);
        sugar.put("teaspoon", 4.3);
        conversionTable.put("Sugar", sugar);

        Map<String, Double> powderedSugar = new HashMap<>();
        powderedSugar.put("cup", 160.0);
        powderedSugar.put("tablespoon", 10.0);
        powderedSugar.put("teaspoon", 3.3);
        conversionTable.put("Powdered sugar", powderedSugar);

        Map<String, Double> honey = new HashMap<>();
        honey.put("cup", 360.0);
        honey.put("tablespoon", 22.0);
        honey.put("teaspoon", 7.0);
        conversionTable.put("Honey", honey);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_converter);

        productSpinner = findViewById(R.id.productSpinner);
        unitSpinner = findViewById(R.id.unitSpinner);
        quantityInput = findViewById(R.id.quantityInput); // Ensure this ID exists in your layout XML.
        resultText = findViewById(R.id.resultText);
        Button submitBtn = findViewById(R.id.submitBtn);
        resultUnitSpinner = findViewById(R.id.resultUnitSpinner);

        setupResultUnitSpinner();
        setupProductSpinner();
        setupUnitSpinner();

        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAndDisplayResult();
            }
        });
    }

    private void setupResultUnitSpinner() {
        ArrayAdapter<CharSequence> unitAdapter = ArrayAdapter.createFromResource(this,
                R.array.result_unit_array, android.R.layout.simple_spinner_item);
        unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        resultUnitSpinner.setAdapter(unitAdapter);
    }


    private void setupProductSpinner() {
        ArrayAdapter<CharSequence> productAdapter = ArrayAdapter.createFromResource(this,
                R.array.product_array, android.R.layout.simple_spinner_item);
        productAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        productSpinner.setAdapter(productAdapter);
    }

    private void setupUnitSpinner() {
        ArrayAdapter<CharSequence> unitAdapter = ArrayAdapter.createFromResource(this,
                R.array.unit_array, android.R.layout.simple_spinner_item);
        unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unitSpinner.setAdapter(unitAdapter);
    }

    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    private void calculateAndDisplayResult() {
        String selectedProduct = productSpinner.getSelectedItem().toString();
        String selectedUnit = unitSpinner.getSelectedItem().toString();
        String quantityString = quantityInput.getText().toString();
        String selectedResultUnit = resultUnitSpinner.getSelectedItem().toString();

        if (TextUtils.isEmpty(quantityString)) {
            Toast.makeText(this, "Write a number.", Toast.LENGTH_SHORT).show();
            return;
        }

        double quantity;
        try {
            quantity = Double.parseDouble(quantityString);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Incorrect number.", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Double> productConversion = conversionTable.get(selectedProduct);
        if (productConversion != null) {
            Double conversionRatio = productConversion.get(selectedUnit);
            if (conversionRatio != null) {
                double resultInGrams = quantity * conversionRatio;
                double finalResult;

                switch (selectedResultUnit) {
                    case "oz":
                        finalResult = resultInGrams * 0.035274;
                        resultText.setText(String.format("%.2f oz", finalResult));
                        break;
                    case "kg":
                        finalResult = resultInGrams / 1000.0;
                        resultText.setText(String.format("%.2f kg", finalResult));
                        break;
                    case "g":
                    default:
                        resultText.setText(String.format("%.2f g", resultInGrams));
                        break;
                }
            } else {
                resultText.setText("No conversion data available for the selected unit.");
            }
        } else {
            resultText.setText("Please try again.");
        }
    }
}

package com.wafi.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CalculatorActivity extends AppCompatActivity {

    EditText etWeight, etPrice;
    RadioGroup rgGoldType;
    RadioButton rbKeep, rbWear;
    Button btnCalculate;

    static final double NISAB_KEEP = 85.0;
    static final double NISAB_WEAR = 200.0;
    static final double ZAKAT_RATE = 0.025;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        etWeight     = findViewById(R.id.etWeight);
        etPrice      = findViewById(R.id.etPrice);
        rgGoldType   = findViewById(R.id.rgGoldType);
        rbKeep       = findViewById(R.id.rbKeep);
        rbWear       = findViewById(R.id.rbWear);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });
    }

    private void calculateZakat() {

        String weightStr = etWeight.getText().toString().trim();
        String priceStr  = etPrice.getText().toString().trim();

        // Validate inputs
        if (weightStr.isEmpty()) {
            etWeight.setError("Sila masukkan berat emas");
            return;
        }
        if (priceStr.isEmpty()) {
            etPrice.setError("Sila masukkan harga semasa");
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double price  = Double.parseDouble(priceStr);

        if (weight <= 0 || price <= 0) {
            Toast.makeText(this, "Nilai mesti lebih dari 0", Toast.LENGTH_SHORT).show();
            return;
        }

        // Determine gold type
        boolean isKeep  = rbKeep.isChecked();
        double nisab    = isKeep ? NISAB_KEEP : NISAB_WEAR;
        String goldType = isKeep ? "Simpan (Keep)" : "Pakai (Wear)";

        // Calculate
        double totalGoldValue  = weight * price;
        double zakatableWeight = weight - nisab;
        double zakatPayable    = 0;
        double totalZakat      = 0;

        if (zakatableWeight > 0) {
            zakatPayable = zakatableWeight * price;
            totalZakat   = ZAKAT_RATE * zakatPayable;
        }

        // Send results to ResultActivity
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("weight",          weight);
        intent.putExtra("price",           price);
        intent.putExtra("goldType",        goldType);
        intent.putExtra("nisab",           nisab);
        intent.putExtra("totalGoldValue",  totalGoldValue);
        intent.putExtra("zakatableWeight", zakatableWeight);
        intent.putExtra("zakatPayable",    zakatPayable);
        intent.putExtra("totalZakat",      totalZakat);
        startActivity(intent);
    }
}
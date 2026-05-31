package com.wafi.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Get data from CalculatorActivity
        Intent intent          = getIntent();
        double weight          = intent.getDoubleExtra("weight", 0);
        double price           = intent.getDoubleExtra("price", 0);
        String goldType        = intent.getStringExtra("goldType");
        double nisab           = intent.getDoubleExtra("nisab", 0);
        double totalGoldValue  = intent.getDoubleExtra("totalGoldValue", 0);
        double zakatableWeight = intent.getDoubleExtra("zakatableWeight", 0);
        double zakatPayable    = intent.getDoubleExtra("zakatPayable", 0);
        double totalZakat      = intent.getDoubleExtra("totalZakat", 0);

        // Bind views
        TextView tvTotalZakat      = findViewById(R.id.tvTotalZakat);
        TextView tvZakatStatus     = findViewById(R.id.tvZakatStatus);
        TextView tvTotalValue      = findViewById(R.id.tvTotalValue);
        TextView tvNisabLabel      = findViewById(R.id.tvNisabLabel);
        TextView tvZakatableWeight = findViewById(R.id.tvZakatableWeight);
        TextView tvZakatPayable    = findViewById(R.id.tvZakatPayable);
        TextView tvFinalZakat      = findViewById(R.id.tvFinalZakat);
        Button   btnReset          = findViewById(R.id.btnReset);

        // Fill in the values
        tvTotalZakat.setText(String.format(Locale.getDefault(), "RM %.2f", totalZakat));

        // Show wajib or tidak wajib
        if (totalZakat > 0) {
            tvZakatStatus.setText("● Wajib Zakat");
            tvZakatStatus.setTextColor(Color.parseColor("#FFCCCC"));
        } else {
            tvZakatStatus.setText("● Tidak Wajib Zakat");
            tvZakatStatus.setTextColor(Color.parseColor("#AAFFAA"));
        }

        tvTotalValue.setText(String.format(Locale.getDefault(), "RM %.2f", totalGoldValue));

        tvNisabLabel.setText(String.format(Locale.getDefault(), "Berat − Nisab (%.0fg)", nisab));

        if (zakatableWeight <= 0) {
            tvZakatableWeight.setText(String.format(Locale.getDefault(),
                    "%.1f − %.0f = %.1f (tiada zakat)", weight, nisab, zakatableWeight));
        } else {
            tvZakatableWeight.setText(String.format(Locale.getDefault(),
                    "%.1f − %.0f = %.1fg", weight, nisab, zakatableWeight));
        }

        tvZakatPayable.setText(String.format(Locale.getDefault(), "RM %.2f", zakatPayable));
        tvFinalZakat.setText(String.format(Locale.getDefault(), "RM %.2f", totalZakat));

        // Reset button — go back to calculator
        btnReset.setOnClickListener(v -> finish());
    }
}
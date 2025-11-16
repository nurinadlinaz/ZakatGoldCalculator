package com.example.zakatgoldcalculator;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    EditText inputWeight, inputPrice;
    RadioButton radioKeep, radioWear;
    Button btnCalculate, btnReset;
    TextView tvTotalGoldValue, tvZakatPayableValue, tvTotalZakat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar myToolbar = findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);



        // Initialize views
        inputWeight = findViewById(R.id.inputWeight);
        inputPrice = findViewById(R.id.inputPrice);
        radioKeep = findViewById(R.id.radioKeep);
        radioWear = findViewById(R.id.radioWear);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);

        tvTotalGoldValue = findViewById(R.id.tvTotalGoldValue);
        tvZakatPayableValue = findViewById(R.id.tvZakatValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);

        //button reset
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                inputWeight.setText("");
                inputPrice.setText("");

                radioKeep.setChecked(false);
                radioWear.setChecked(false);

                tvTotalGoldValue.setText("RM 0.00");
                tvZakatPayableValue.setText("RM 0.00");
                tvTotalZakat.setText("RM 0.00");

                Toast.makeText(MainActivity.this, "Form reset", Toast.LENGTH_SHORT).show();
            }
        });


        // Calculate button click listener
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Input validation
                if (inputWeight.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter gold weight", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (inputPrice.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter gold price per gram", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!radioKeep.isChecked() && !radioWear.isChecked()) {
                    Toast.makeText(MainActivity.this, "Please select gold type", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double weight = Double.parseDouble(inputWeight.getText().toString());
                    double price = Double.parseDouble(inputPrice.getText().toString());

                    if (weight <= 0 || price <= 0) {
                        Toast.makeText(MainActivity.this, "Weight and price must be positive numbers", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double x = radioKeep.isChecked() ? 85 : 200;

                    double totalGoldValue = weight * price;
                    double zakatPayableWeight = Math.max(weight - x, 0);
                    double zakatPayableValue = zakatPayableWeight * price;
                    double totalZakat = zakatPayableValue * 0.025;

                    // Update TextViews
                    tvTotalGoldValue.setText(String.format("RM %.2f", totalGoldValue));
                    tvZakatPayableValue.setText(String.format("RM %.2f", zakatPayableValue));
                    tvTotalZakat.setText(String.format("RM %.2f", totalZakat));

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Invalid input. Please enter numbers only.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Inflate menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    // Handle menu clicks
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int selected = item.getItemId();

        if (selected == R.id.menuShare) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out my Zakat Gold Application - https://github.com/nurinadlinaz/ZakatGoldCalculator.git");
            startActivity(Intent.createChooser(shareIntent, "null"));
            return true;
        }

        else if (selected == R.id.menuAbout) {
            Intent aboutIntent = new Intent(this, AboutActivity.class);
            startActivity(aboutIntent);

        } else if (selected == R.id.menuSettings) {
            Toast.makeText(this, "settings clicked", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}

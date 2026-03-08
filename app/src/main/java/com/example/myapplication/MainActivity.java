package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private Button btPlus;
    private Button btMinus;
    private Button btTimes;
    private Button btDivide;

    private EditText etFirstNumber;
    private EditText etSecondNumber;

    private TextView tvResult;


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

        btPlus = findViewById(R.id.buttonPlus);
        btMinus = findViewById(R.id.buttonMinus);
        btTimes = findViewById(R.id.buttonTimes);
        btDivide = findViewById(R.id.buttonDivide);

        etFirstNumber = findViewById(R.id.firstNumber);
        etSecondNumber = findViewById(R.id.secondNumber);

        tvResult = findViewById(R.id.result);

        DecimalFormat decimalFormat = new DecimalFormat("#.##");

        btPlus.setOnClickListener((view) -> {
            try {
                float value = Float.parseFloat(etFirstNumber.getText().toString()) + Float.parseFloat(etSecondNumber.getText().toString());
                tvResult.setText(String.valueOf(decimalFormat.format(value)));
            } catch (Exception e) {
                tvResult.setText("Invalid input");
            }
        });

        btMinus.setOnClickListener((view) -> {
            try {
                float value = Float.parseFloat(etFirstNumber.getText().toString()) - Float.parseFloat(etSecondNumber.getText().toString());
                tvResult.setText(String.valueOf(decimalFormat.format(value)));
            } catch (Exception e) {
                tvResult.setText("Invalid input");
            }
        });

        btTimes.setOnClickListener((view) -> {
            try {
                float value = Float.parseFloat(etFirstNumber.getText().toString()) * Float.parseFloat(etSecondNumber.getText().toString());
                tvResult.setText(String.valueOf(decimalFormat.format(value)));
            } catch (Exception e) {
                tvResult.setText("Invalid input");
            }
        });

        btDivide.setOnClickListener((view) -> {
            try {
                float value = Float.parseFloat(etFirstNumber.getText().toString()) / Float.parseFloat(etSecondNumber.getText().toString());
                tvResult.setText(String.valueOf(decimalFormat.format(value)));
            } catch (Exception e) {
                tvResult.setText("Invalid input");
            }
        });
    }
}
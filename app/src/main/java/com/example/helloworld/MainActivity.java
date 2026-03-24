package com.example.helloworld;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView resultDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstOperand = 0;
    private boolean isOperatorClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultDisplay = findViewById(R.id.result);

        setNumericClickListener(R.id.btn_0, "0");
        setNumericClickListener(R.id.btn_1, "1");
        setNumericClickListener(R.id.btn_2, "2");
        setNumericClickListener(R.id.btn_3, "3");
        setNumericClickListener(R.id.btn_4, "4");
        setNumericClickListener(R.id.btn_5, "5");
        setNumericClickListener(R.id.btn_6, "6");
        setNumericClickListener(R.id.btn_7, "7");
        setNumericClickListener(R.id.btn_8, "8");
        setNumericClickListener(R.id.btn_9, "9");
        setNumericClickListener(R.id.btn_dot, ".");

        setOperatorClickListener(R.id.add_button, "+");
        setOperatorClickListener(R.id.subtract_button, "-");
        setOperatorClickListener(R.id.multiply_button, "×");
        setOperatorClickListener(R.id.divide_button, "÷");

        findViewById(R.id.btn_ac).setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            firstOperand = 0;
            resultDisplay.setText("0");
        });

        findViewById(R.id.btn_equals).setOnClickListener(v -> calculateResult());

        findViewById(R.id.btn_plus_minus).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double val = Double.parseDouble(currentInput);
                val = val * -1;
                currentInput = String.valueOf(val);
                if (currentInput.endsWith(".0")) {
                    currentInput = currentInput.substring(0, currentInput.length() - 2);
                }
                resultDisplay.setText(currentInput);
            }
        });

        findViewById(R.id.btn_percent).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double val = Double.parseDouble(currentInput);
                val = val / 100;
                currentInput = String.valueOf(val);
                resultDisplay.setText(currentInput);
            }
        });
    }

    private void setNumericClickListener(int id, String value) {
        findViewById(id).setOnClickListener(v -> {
            if (isOperatorClicked) {
                currentInput = "";
                isOperatorClicked = false;
            }
            currentInput += value;
            resultDisplay.setText(currentInput);
        });
    }

    private void setOperatorClickListener(int id, String op) {
        findViewById(id).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstOperand = Double.parseDouble(currentInput);
                operator = op;
                isOperatorClicked = true;
            }
        });
    }

    private void calculateResult() {
        if (!currentInput.isEmpty() && !operator.isEmpty()) {
            double secondOperand = Double.parseDouble(currentInput);
            double result = 0;
            switch (operator) {
                case "+":
                    result = firstOperand + secondOperand;
                    break;
                case "-":
                    result = firstOperand - secondOperand;
                    break;
                case "×":
                    result = firstOperand * secondOperand;
                    break;
                case "÷":
                    if (secondOperand != 0) {
                        result = firstOperand / secondOperand;
                    } else {
                        resultDisplay.setText("Error");
                        return;
                    }
                    break;
            }
            String resultStr = String.valueOf(result);
            if (resultStr.endsWith(".0")) {
                resultStr = resultStr.substring(0, resultStr.length() - 2);
            }
            resultDisplay.setText(resultStr);
            currentInput = resultStr;
            operator = "";
        }
    }
}

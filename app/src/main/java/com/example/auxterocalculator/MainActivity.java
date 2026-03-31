package com.example.auxterocalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvExpression, tvResult;
    private StringBuilder currentInput = new StringBuilder();
    private double firstOperand = Double.NaN;
    private String currentOperator = "";
    private boolean isOperatorClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        setNumberClickListener();
        setOperatorClickListener();

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
        findViewById(R.id.btnC).setOnClickListener(v -> clearAll());
        findViewById(R.id.btnBack).setOnClickListener(v -> deleteLast());
        findViewById(R.id.btnDot).setOnClickListener(v -> addDot());
    }

    private void setNumberClickListener() {
        int[] ids = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            if (isOperatorClicked) {
                currentInput.setLength(0);
                isOperatorClicked = false;
            }
            currentInput.append(b.getText().toString());
            tvResult.setText(currentInput.toString());
        };
        for (int id : ids) findViewById(id).setOnClickListener(listener);
    }

    private void setOperatorClickListener() {
        int[] ids = {R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv};
        View.OnClickListener listener = v -> {
            if (currentInput.length() > 0) {
                if (!Double.isNaN(firstOperand)) {
                    calculate();
                }
                firstOperand = Double.parseDouble(currentInput.toString());
                currentOperator = ((Button) v).getText().toString();
                tvExpression.setText(firstOperand + " " + currentOperator);
                isOperatorClicked = true;
            }
        };
        for (int id : ids) findViewById(id).setOnClickListener(listener);
    }

    private void calculate() {
        if (!Double.isNaN(firstOperand) && currentInput.length() > 0) {
            double secondOperand = Double.parseDouble(currentInput.toString());
            double result = 0;
            switch (currentOperator) {
                case "+": result = firstOperand + secondOperand; break;
                case "-": result = firstOperand - secondOperand; break;
                case "×": result = firstOperand * secondOperand; break;
                case "÷": result = secondOperand != 0 ? firstOperand / secondOperand : 0; break;
            }
            tvExpression.setText(firstOperand + " " + currentOperator + " " + secondOperand + " =");
            tvResult.setText(String.valueOf(result));
            currentInput = new StringBuilder(String.valueOf(result));
            firstOperand = Double.NaN;
        }
    }

    private void clearAll() {
        currentInput.setLength(0);
        firstOperand = Double.NaN;
        currentOperator = "";
        tvExpression.setText("");
        tvResult.setText("0");
    }

    private void deleteLast() {
        if (currentInput.length() > 0) {
            currentInput.deleteCharAt(currentInput.length() - 1);
            tvResult.setText(currentInput.length() > 0 ? currentInput.toString() : "0");
        }
    }

    private void addDot() {
        if (!currentInput.toString().contains(".")) {
            currentInput.append(".");
            tvResult.setText(currentInput.toString());
        }
    }
}

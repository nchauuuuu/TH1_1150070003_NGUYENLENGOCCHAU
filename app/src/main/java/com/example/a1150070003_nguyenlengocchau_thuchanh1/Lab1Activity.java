package com.example.a1150070003_nguyenlengocchau_thuchanh1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.Random;
import java.util.Stack;
import android.content.Intent;
import android.net.Uri;

public class Lab1Activity extends AppCompatActivity {
    TextView tvDisplay, txtNumber;
    ImageView imgDice;
    Button btnRandom, btnDice;
    Random random = new Random();
    StringBuilder currentExpr = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab1);

        // ---------------- BÀI 1 + 2 ----------------
        tvDisplay = findViewById(R.id.tvDisplay);
        txtNumber = findViewById(R.id.txtNumber);
        imgDice = findViewById(R.id.imgDice);
        btnRandom = findViewById(R.id.btnRandom);
        btnDice = findViewById(R.id.btnDice);

        int[] ids = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
                R.id.btnDot, R.id.btnEqual, R.id.btnClear, R.id.btnPercent
        };

        // 🎯 Máy tính (Bài 1)
        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            String text = b.getText().toString();

            switch (text) {
                case "C":
                    currentExpr.setLength(0);
                    tvDisplay.setText("0");
                    break;

                case "=":
                    try {
                        String expr = currentExpr.toString()
                                .replace("×", "*")
                                .replace("÷", "/")
                                .replace("%", "/100");
                        double result = evaluate(expr);
                        tvDisplay.setText(removeTrailingZero(result));
                        currentExpr.setLength(0);
                    } catch (Exception e) {
                        tvDisplay.setText("Lỗi");
                        currentExpr.setLength(0);
                    }
                    break;

                default:
                    currentExpr.append(text);
                    tvDisplay.setText(currentExpr.toString());
                    break;
            }
        };

        for (int id : ids) {
            findViewById(id).setOnClickListener(listener);
        }

        // ---------------- BÀI 2: RANDOM & XÚC XẮC ----------------
        btnRandom.setOnClickListener(v -> {
            int num = random.nextInt(6) + 1; // ✅ chỉ random từ 1 đến 6
            txtNumber.setText(String.valueOf(num));

            // đổi hình xúc xắc tương ứng
            int resId = getResources().getIdentifier("dice" + num, "drawable", getPackageName());
            imgDice.setImageResource(resId);
        });

        btnDice.setOnClickListener(v -> {
            int face = random.nextInt(6) + 1;
            txtNumber.setText(String.valueOf(face));
            int resId = getResources().getIdentifier("dice" + face, "drawable", getPackageName());
            imgDice.setImageResource(resId);
        });

        // ---------------- BÀI 3: GỌI ĐIỆN & NHẮN TIN ----------------
        EditText edtPhone = findViewById(R.id.edtPhone);
        Button btnCall = findViewById(R.id.btnCall);
        Button btnSMS = findViewById(R.id.btnSMS);

        btnCall.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            if (phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
                return;
            }
            String uri = "tel:" + phone;
            startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse(uri)));
        });

        btnSMS.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            if (phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
                return;
            }
            String uri = "smsto:" + phone;
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse(uri));
            intent.putExtra("sms_body", "Xin chào, đây là tin nhắn thử nghiệm!");
            startActivity(intent);
        });

        // ---------------- CHUYỂN QUA LAB 2 ----------------
        Button btnGoToLab2 = findViewById(R.id.btnGoToLab2);
        if (btnGoToLab2 != null) {
            btnGoToLab2.setOnClickListener(v -> {
                Intent intent = new Intent(Lab1Activity.this, Lab2Activity.class);
                startActivity(intent);
                overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
            });
        }
    }

    // ========== HÀM TÍNH BIỂU THỨC ==========
    private double evaluate(String expression) {
        Stack<Double> numbers = new Stack<>();
        Stack<Character> operations = new Stack<>();
        int i = 0;
        while (i < expression.length()) {
            char c = expression.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                StringBuilder num = new StringBuilder();
                while (i < expression.length() && (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    num.append(expression.charAt(i++));
                }
                numbers.push(Double.parseDouble(num.toString()));
                continue;
            } else if (c == '(') {
                operations.push(c);
            } else if (c == ')') {
                while (operations.peek() != '(') {
                    numbers.push(applyOp(operations.pop(), numbers.pop(), numbers.pop()));
                }
                operations.pop();
            } else if ("+-*/".indexOf(c) != -1) {
                while (!operations.isEmpty() && hasPrecedence(c, operations.peek())) {
                    numbers.push(applyOp(operations.pop(), numbers.pop(), numbers.pop()));
                }
                operations.push(c);
            }
            i++;
        }

        while (!operations.isEmpty()) {
            numbers.push(applyOp(operations.pop(), numbers.pop(), numbers.pop()));
        }

        return numbers.pop();
    }

    private boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')') return false;
        return (op1 != '*' && op1 != '/') || (op2 != '+' && op2 != '-');
    }

    private double applyOp(char op, double b, double a) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b == 0 ? 0 : a / b;
        }
        return 0;
    }

    private String removeTrailingZero(double num) {
        if (num == (long) num)
            return String.format("%d", (long) num);
        else
            return String.format("%s", num);
    }
}

package com.example.calc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

     EditText fnet, snet;
     TextView rslttv;
     Button btnadd, btnsub, btnmul, btndiv;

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
        rslttv = findViewById(R.id.rslt);
        fnet = findViewById(R.id.fn);
        snet = findViewById(R.id.sn);
        btnadd= assignId(R.id.add);
        btnsub= assignId(R.id.sub);
        btnmul= assignId(R.id.mul);
        btndiv= assignId(R.id.div);



    }
    Button assignId(int id) {
        Button b = findViewById(id);
        b.setOnClickListener(this); // attach onClick handler (this Activity)
        return b;
    }
    double parseDecimal(String text) {

        // Step 1: remove spaces
        text = text.trim();

        // Step 2: if user entered nothing, treat as 0
        if (text.isEmpty()) {
            return 0.0;
        }

        // Step 3: fix weird cases
        if (text.equals(".")) {
            text = "0.0";
        }
        if (text.equals("-")) {
            text = "0.0";
        }

        // Step 4: try converting to number
        try {
            return Double.parseDouble(text);
        } catch (Exception e) {
            return 0.0;  // safest fallback
        }
    }

    @Override
    public void onClick(View v) {
        double num1 = parseDecimal(fnet.getText().toString());
        double num2 = parseDecimal(snet.getText().toString());
        double result = 0;

        if (v.getId() == R.id.add) {
            result = num1 + num2;
        } else if (v.getId() == R.id.sub) {
            result = num1 - num2;
        } else if (v.getId() == R.id.mul) {
            result = num1 * num2;
        } else if (v.getId() == R.id.div) {
            if (num2 != 0) result = num1 / num2;
            else {
                rslttv.setText("Error: Div by 0");
                return;
            }
        }

        rslttv.setText(String.valueOf(result));
    }




}
package com.example.calculatorapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    EditText number1,number2;
    TextView result;
    Button addBtn,subBtn,mulBtn,divBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        number1=findViewById(R.id.number1);
        number2=findViewById(R.id.number2);
        result=findViewById(R.id.result);

        addBtn=findViewById(R.id.addBtn);
        subBtn=findViewById(R.id.subBtn);
        mulBtn=findViewById(R.id.mulBtn);
        divBtn=findViewById(R.id.divBtn);

        addBtn.setOnClickListener(v -> calculate("+"));
       subBtn.setOnClickListener(v -> calculate("-"));
        mulBtn.setOnClickListener(v -> calculate("*"));
        divBtn.setOnClickListener(v -> calculate("/"));

    }
     private  void calculate(String operator){

        double num1=Double.parseDouble(number1.getText().toString());
        double num2=Double.parseDouble(number2.getText().toString());
        double res=0;

        switch (operator){

            case "+": res=num1+num2; break;
            case "-": res=num1-num2; break;
            case "*": res=num1*num2; break;
            case "/":
                if (num2!=0)
                    res=num1/num2;
                else {
                    result.setText("can not divided by 0");
                }

        }

               result.setText("Result:"+res);
     }
}

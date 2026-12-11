package com.example.prac3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.Button;


public class MainActivity extends AppCompatActivity {

    EditText resultBox;
    int operand1=-1;
    int operand2=-1;
    int numTracker=-1;
    String operator="";
    int[] output;

    int[] numOperation(int operand1, int operand2, int numTracker, String operator){
        if(operand1==-1){
            operand1=numTracker;
            resultBox.setText(Integer.toString(operand1));
        } else if(operand1!=-1 && operator.equals("")){
            operand1=(operand1*10)+numTracker;
            resultBox.setText(Integer.toString(operand1));
        } else if(operand1!=-1 && !operator.equals("") && operand2!=-1){
            operand2=(operand2*10)+numTracker;
            resultBox.setText(Integer.toString(operand2));
        } else{
            operand2=numTracker;
            resultBox.setText(Integer.toString(operand2));
        }

        return new int[]{operand1, operand2};
    }

    int performOperation(int operand1, int operand2, String operator){
        if(operator.equals("+")){
            int res=operand1+operand2;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if(operator.equals("-")){
            int res=operand1-operand2;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if (operator.equals("*")){
            int res=operand1*operand2;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if (operator.equals("/")){
            int res=-1;
            if(operand2!=0) {
                res = operand1 / operand2;
                resultBox.setText(Integer.toString(res));
            }else{
                resultBox.setText("cant be divide by zero");
            }
            return res;
        } else{
            return -1;
        }
    }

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

        Button equalToButton=findViewById(R.id.equalToButton);
        Button clearButton=findViewById(R.id.clearButton);
        Button num9Button=findViewById(R.id.num9Button);
        Button addButton=findViewById(R.id.addButton);

        Button num6Button=findViewById(R.id.num6Button);
        Button num7Button=findViewById(R.id.num7Button);
        Button num8Button=findViewById(R.id.num8Button);
        Button subButton=findViewById(R.id.subButton);

        Button num5Button=findViewById(R.id.num5Button);
        Button num4Button=findViewById(R.id.num4Button);
        Button num3Button=findViewById(R.id.num3Button);
        Button mulButton=findViewById(R.id.mulButton);

        Button num0Button=findViewById(R.id.num0Button);
        Button num1Button=findViewById(R.id.num1Button);
        Button num2Button=findViewById(R.id.num2Button);
        Button divButton=findViewById(R.id.divButton);

        resultBox=findViewById(R.id.resultBox);

        equalToButton.setOnClickListener(e->{
            operand1=performOperation(operand1, operand2, operator);
            operand2=-1;
            operator="";
        });

        clearButton.setOnClickListener(e->{
            resultBox.setText("");
            operand1=-1;
            operand2=-1;
            operator="";
        });

        num9Button.setOnClickListener(e->{
            numTracker=9;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num8Button.setOnClickListener(e->{
            numTracker=8;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num7Button.setOnClickListener(e->{
            numTracker=7;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num6Button.setOnClickListener(e->{
            numTracker=6;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num5Button.setOnClickListener(e->{
            numTracker=5;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num4Button.setOnClickListener(e->{
            numTracker=4;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num3Button.setOnClickListener(e->{
            numTracker=3;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num2Button.setOnClickListener(e->{
            numTracker=2;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        num1Button.setOnClickListener(e->{
            numTracker=1;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });
        num0Button.setOnClickListener(e->{
            numTracker=0;
            output=numOperation(operand1, operand2, numTracker, operator);
            operand1=output[0];
            operand2=output[1];
        });

        addButton.setOnClickListener(e->{
            operator="+";
            resultBox.setText(operator);
        });

        subButton.setOnClickListener(e->{
            operator="-";
            resultBox.setText(operator);
        });

        mulButton.setOnClickListener(e->{
            operator="*";
            resultBox.setText(operator);
        });

        divButton.setOnClickListener(e->{
            operator="/";
            resultBox.setText(operator);
        });

    }
}
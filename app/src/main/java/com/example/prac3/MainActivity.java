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
    int val=-1;
    int currNum=-1;
    String operator="";

    int performOperation(int val, int currNum, String operator){
        if(operator.equals("+")){
            int res=val+currNum;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if(operator.equals("-")){
            int res=val-currNum;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if (operator.equals("*")){
            int res=val*currNum;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if (operator.equals("/")){
            int res=-1;
            if(currNum==0) {
                res = val / currNum;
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
            val=performOperation(val, currNum, operator);
        });

        clearButton.setOnClickListener(e->{
            resultBox.setText("");
            val=-1;
            operator="";
        });

        num9Button.setOnClickListener(e->{
            currNum=9;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else if(!operator.equals("") && val!=-1){
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num8Button.setOnClickListener(e->{
            currNum=8;
            if(val!=-1 && operator.equals("")) {
                val = (val * 10) + currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num7Button.setOnClickListener(e->{
            currNum=7;
            if(val!=-1 && operator.equals("")) {
                val = (val * 10) + currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num6Button.setOnClickListener(e->{
            currNum=6;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num5Button.setOnClickListener(e->{
            currNum=5;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num4Button.setOnClickListener(e->{
            currNum=4;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num3Button.setOnClickListener(e->{
            currNum=3;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num2Button.setOnClickListener(e->{
            currNum=2;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num1Button.setOnClickListener(e->{
            currNum=1;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });
        num0Button.setOnClickListener(e->{
            currNum=0;
            if(val!=-1 && operator.equals("")){
                val=(val*10)+currNum;
                resultBox.setText(Integer.toString(val));
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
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
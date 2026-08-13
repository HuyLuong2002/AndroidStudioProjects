package com.example.bmicalculator;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void btTinh(View view) {
        TextView BMITXT = findViewById(R.id.textBMITXT);
        TextView KetquaTXT = findViewById(R.id.textKQTXT);
        EditText HeightTXT = findViewById(R.id.editTextTextHeight);
        EditText WeightTXT = findViewById(R.id.editTextTextWeight);
        String Height = HeightTXT.getText().toString();
        String Weight = WeightTXT.getText().toString();
        if(Height.equals("") || Weight.equals("")){
            KetquaTXT.setText("Thong tin rong!");
        }
        else{
            float h = Float.parseFloat(Height);
            float w = Float.parseFloat(Weight);
            double BMI = Math.round(w/Math.pow(h*1.0/100,2) * 100) / 100.0;
            BMITXT.setText(""+BMI);
            if(BMI >= 30){
                KetquaTXT.setText("Béo phì độ 2");
            }
            else if(BMI <= 29.9 && BMI >= 25){
                KetquaTXT.setText("Béo phì độ 1");
            }
            else if(BMI <= 24.9 && BMI >= 23){
                KetquaTXT.setText("Nguy cơ béo phì");
            }
            else if(BMI <= 22.9 && BMI >= 18.5){
                KetquaTXT.setText("Bình thường");
            }
            else {
                KetquaTXT.setText("Gầy");
            }
        }
    }
}
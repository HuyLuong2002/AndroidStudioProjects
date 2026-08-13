package com.example.onthick;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class ThirdActivity extends AppCompatActivity {

    private String user;
    private EditText edtSoA, edtSoB;
//    private Button btLuu;
    private RadioButton rbSoA, rbSoB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        //get intent từ SecondActivity để lấy tên người dùng
        Intent intent = getIntent();
        user = intent.getStringExtra("user");

        edtSoA = (EditText) findViewById(R.id.edtSoA);
        edtSoB = (EditText) findViewById(R.id.edtSoB);
        Button btLuu = (Button) findViewById(R.id.btLuu);
        rbSoA = (RadioButton) findViewById(R.id.rbSoA);
        rbSoB = (RadioButton) findViewById(R.id.rbSoB);

        btLuu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String soA = edtSoA.getText().toString();
                String soB = edtSoB.getText().toString();
                Boolean checkA = rbSoA.isChecked();
                //để kiểm tra người dùng có tick vào 1 trong 2 radio button không
                Boolean checkB = rbSoB.isChecked();
                if (soA.equals("") || soB.equals("")) {
                    Toast.makeText(ThirdActivity.this, "Mời nhập đủ số a và số b", Toast.LENGTH_SHORT).show();
                    return;
                } else if (checkA == false && checkB == false) {
                    Toast.makeText(ThirdActivity.this, "Mời chọn so sánh số lớn hơn", Toast.LENGTH_SHORT).show();
                    return;
                } else {
                    DBHelper dbHelper = new DBHelper(ThirdActivity.this);
                    String res = "null";
                    if (checkA == true) {
                        res = dbHelper.addRecord(user, soA, soB, soA);
                    } else if (checkB == true) {
                        res = dbHelper.addRecord(user, soA, soB, soB);
                    }
                    Toast.makeText(ThirdActivity.this, res, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
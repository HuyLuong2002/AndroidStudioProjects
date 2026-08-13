package com.example.onthick;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.Map;
import java.util.Random;

public class SecondActivity extends AppCompatActivity {

    private String user;
    private ListView lvListNumber;
    private Button btSoSanh;
    private ArrayList<String> listNumber; // chứa danh sách các số cần so sánh
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        //get intent từ login activity
        Intent intent = getIntent();
        user = intent.getStringExtra("user");

        listNumber = new ArrayList<>();
        lvListNumber = (ListView) findViewById(R.id.lvListNumber);
        btSoSanh = findViewById(R.id.btSoSanh);
        //Tạo số ngẫu nhiên để có danh sách các số cần so sánh
        //Ở đây chúng ta thực hiện tạo 10 cặp số
        for (int i = 1; i <= 10; i++) {
            //Lưu các số cần so sánh theo dạng cặp số lần lượt là a b
            String soA = String.valueOf(createNumber());
            String soB = String.valueOf(createNumber());
            String cap_so = soA + " " + soB;
            listNumber.add(cap_so);
        }
        //đưa dữ liệu vào listview
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listNumber);
        lvListNumber.setAdapter(adapter);

        //Nút so sánh để chuyển sang activity so sánh 2 số
        btSoSanh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent thirdActivity = new Intent(SecondActivity.this, ThirdActivity.class);
                thirdActivity.putExtra("user", user); //gửi thông tin người dùng sang ThirdActivity
                startActivity(thirdActivity);
            }
        });
    }

    public int createNumber() {
        //tạo ngẫu nhiên các số từ 1 tới 100
        Random random = new Random();
        return random.nextInt(100) + 1;
    }
}
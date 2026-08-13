package com.example.assignment4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class NoInternetActivity extends AppCompatActivity {
    private TextView tv_no_internet_location;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_no_internet);

        tv_no_internet_location = findViewById(R.id.no_internet_location);
        Intent intent = getIntent();
        String location = intent.getStringExtra("location");
        tv_no_internet_location.setText(location);
    }
}

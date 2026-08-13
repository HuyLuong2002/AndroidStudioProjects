package com.example.lab81;

import android.os.Bundle;
import android.os.Environment;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class SecondActivity extends AppCompatActivity implements View.OnClickListener {

    private Button buttonRead,buttonWrite;
    private EditText editText,editText1;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        //Get view id
        buttonRead = findViewById(R.id.buttonRead2);
        buttonWrite = findViewById(R.id.buttonWrite2);
        editText = findViewById(R.id.editText2);
        editText1 = findViewById(R.id.editText3);

        buttonRead.setOnClickListener(this);
        buttonWrite.setOnClickListener(this);

    }

    public void writeSDCard() throws IOException {
        String sdcard = Environment.getExternalStorageDirectory().getAbsolutePath();
        FileOutputStream fos = new FileOutputStream(new File(sdcard + "/data.txt"),false);
        fos.write((editText1.getText().toString()).getBytes());
        fos.close();
    }

    public void readSDCard() throws IOException {
        FileInputStream fis = new FileInputStream(new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/data.txt"));
        if(fis == null) {
            Toast.makeText(this, "Không tìm được file", Toast.LENGTH_SHORT).show();
            return;
        }

        byte[] buffer = new byte[fis.available()];
        fis.read(buffer);
        String data = new String(buffer);
        editText.setText(data);
        Toast.makeText(this, "Đọc thành công", Toast.LENGTH_SHORT).show();
        fis.close();
    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.buttonRead2) {
            try {
                readSDCard();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else if(v.getId() == R.id.buttonWrite2) {
            try {
                writeSDCard();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

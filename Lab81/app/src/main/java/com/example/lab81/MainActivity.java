package com.example.lab81;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button buttonWrite,buttonClear,buttonRead,buttonClose;
    private EditText editText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Get view ID
        buttonWrite = findViewById(R.id.buttonWrite);
        buttonClear = findViewById(R.id.buttonClear);
        buttonRead = findViewById(R.id.buttonRead);
        buttonClose = findViewById(R.id.buttonClose);
        editText = findViewById(R.id.editText);
        buttonWrite.setOnClickListener(this);
        buttonClear.setOnClickListener(this);
        buttonRead.setOnClickListener(this);
        buttonClose.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.buttonWrite) {
            try {
                writeFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else if(v.getId() == R.id.buttonClear) {
            editText.setText("");
        }
        else if(v.getId() == R.id.buttonRead) {
            try {
                readFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else if(v.getId() == R.id.buttonClose) {
            onDestroy();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    public void writeFile() throws IOException {
        FileOutputStream fos = openFileOutput("data.txt",MODE_PRIVATE);
        fos.write((editText.getText().toString()).getBytes());
        fos.close();
    }

    public void readFile() throws IOException {
        FileInputStream fis = openFileInput("data.txt");
        byte[] buffer = new byte[fis.available()];
        fis.read(buffer);
        String data = new String(buffer);
        editText.setText(data);
        fis.close();
    }

}
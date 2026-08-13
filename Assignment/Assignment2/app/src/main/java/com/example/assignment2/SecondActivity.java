package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import com.example.DAO.DBHelperNote;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class SecondActivity extends AppCompatActivity {
    EditText editText_noteTitle, editText_noteContent, editText_noteImg;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_add_note);

        editText_noteTitle = findViewById(R.id.note_title_add);
        editText_noteContent = findViewById(R.id.note_content_add);
        editText_noteImg = findViewById(R.id.note_img_link_add);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.add_note_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_add_note:
                if(editText_noteTitle.getText().toString().equals("")) {
                    Toast.makeText(this, "Mời nhập tiêu đề của ghi chú", Toast.LENGTH_SHORT).show();
                }
                else {
                    String note_title = editText_noteTitle.getText().toString().trim();
                    String note_content = editText_noteContent.getText().toString().trim();
                    String note_time = new SimpleDateFormat("yyyy/MM/dd HH:mm a").format(Calendar.getInstance().getTime());
                    String note_img = editText_noteImg.getText().toString().trim();
                    DBHelperNote db = new DBHelperNote(this);
                    String res = db.addRecordNote(note_title, note_time, note_content, note_img);
                    Toast.makeText(this, res, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(SecondActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}

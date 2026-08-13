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

public class ThirdActivity extends AppCompatActivity {
    private EditText editText_noteTitle, editText_noteContent, editText_noteImg;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_update_note);
        editText_noteTitle = findViewById(R.id.note_title_update);
        editText_noteContent = findViewById(R.id.note_content_update);
        editText_noteImg = findViewById(R.id.note_img_link_update);
        Intent intent = getIntent();
        String note_title = intent.getStringExtra("title");
        String note_content = intent.getStringExtra("content");
        String note_img = intent.getStringExtra("img");
        editText_noteTitle.setText(note_title);
        editText_noteContent.setText(note_content);
        editText_noteImg.setText(note_img);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.update_note_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_update_note:
                Intent intent = getIntent();
                int id = intent.getIntExtra("id",0);
                String note_title = editText_noteTitle.getText().toString().trim();
                String note_content = editText_noteContent.getText().toString().trim();
                String note_time = new SimpleDateFormat("yyyy/MM/dd HH:mm a").format(Calendar.getInstance().getTime());
                String note_img = editText_noteImg.getText().toString().trim();
                DBHelperNote db = new DBHelperNote(this);
                String res = db.updateRecordNote(id,note_title,note_time,note_content, note_img);
                Toast.makeText(this, res, Toast.LENGTH_SHORT).show();
                Intent intentBack = new Intent(ThirdActivity.this,MainActivity.class);
                startActivity(intentBack);
                finish();
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}

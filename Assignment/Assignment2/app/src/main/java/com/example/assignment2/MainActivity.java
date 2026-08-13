package com.example.assignment2;

import android.content.Intent;
import android.database.Cursor;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.example.DAO.DBHelperNote;
import com.example.custom.CustomAdapterNote;
import com.example.model.Note;

import java.text.ParseException;
import java.util.ArrayList;

public class  MainActivity extends AppCompatActivity {
    public static ArrayList<Note> list_note = new ArrayList<>();
    private ListView lv_list_note;
    private CustomAdapterNote customAdapterNote = null;
    private static int delete_id = 0;
    private static int alarm_note_position = 0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_note_list);
        try {
            getDataNote();
            //Tải dữ liệu lên custom adapter note
            lv_list_note = findViewById(R.id.list_note);
            customAdapterNote = new CustomAdapterNote(this
                    , R.layout.my_list_note, list_note);
            lv_list_note.setAdapter(customAdapterNote);

            //
            registerForContextMenu(lv_list_note);
            // click dài hiện thông báo
            // Lấy đối tượng phần tử cần xóa
            lv_list_note.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
                @Override
                public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                    delete_id = MainActivity.list_note.get(position).getId();
                    alarm_note_position = position;
                    return false;
                }
            });

            lv_list_note.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
                    intent.putExtra("id", MainActivity.list_note.get(position).getId());
                    intent.putExtra("title", MainActivity.list_note.get(position).getTitle());
                    intent.putExtra("content", MainActivity.list_note.get(position).getContent());
                    intent.putExtra("img", MainActivity.list_note.get(position).getImg());
                    startActivity(intent);
                }
            });
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_note_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.alarm_delete_note_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            // xóa note
            case R.id.menu_delete_note:
                if (delete_id != 0) {
                    DBHelperNote db = new DBHelperNote(this);
                    String res = db.deleteRecordNote(delete_id);
                    Toast.makeText(this, res, Toast.LENGTH_SHORT).show();
                    try {
                        getDataNote();
                        lv_list_note.setAdapter(customAdapterNote);
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                }
                break;
            // Thông báo
            case R.id.menu_alarmNote:
                Intent intent = new Intent(MainActivity.this,FourActivity.class);
                intent.putExtra("alarm_note_position", alarm_note_position);
                startActivity(intent);
                break;
        }
        return super.onContextItemSelected(item);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_info:
                Toast.makeText(this, "About", Toast.LENGTH_SHORT).show();
                break;
            case R.id.menu_addNote:
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);
                break;
        }
        return super.onOptionsItemSelected(item);
    }

    public void getDataNote() throws ParseException {
        DBHelperNote db = new DBHelperNote(this);
        Cursor res = db.getDataNote();
        list_note.clear();
        if (res.getCount() == 0) {
            Toast.makeText(this, "Không đọc được dữ liệu note", Toast.LENGTH_SHORT).show();
            return;
        }
        while (res.moveToNext()) {
            Note note = new Note();
            note.setId(res.getInt(0));
            note.setTitle(res.getString(1));
            note.setTime(res.getString(2));
            note.setContent(res.getString(3));
            note.setImg(res.getString(4));
            list_note.add(note);
        }
    }
}
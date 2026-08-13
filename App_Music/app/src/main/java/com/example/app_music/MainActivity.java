package com.example.app_music;

import android.content.Intent;
import android.media.MediaPlayer;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {
    static final String[] music_list = new String[]{"Lesson 1", "Lesson 2", "Lesson 3", "Lesson 4", "Lesson 5"};
    MediaPlayer mediaPlayer = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this
                , android.R.layout.simple_list_item_1, music_list);
        ListView lv = findViewById(R.id.ListView1);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                int index_music = (int) lv.getItemIdAtPosition(position);
                String name_music = lv.getItemAtPosition(position).toString();
                Intent intent = new Intent(MainActivity.this,SecondActivity.class);
                intent.putExtra("index_music",index_music);
                intent.putExtra("name_music", name_music);
                startActivity(intent);
            }
        });
    }
}
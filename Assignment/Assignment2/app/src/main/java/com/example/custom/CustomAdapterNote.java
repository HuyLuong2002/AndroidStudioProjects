package com.example.custom;

import android.content.Context;
import androidx.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.assignment2.MainActivity;
import com.example.assignment2.R;
import com.example.model.Note;

import java.util.List;

public class CustomAdapterNote extends ArrayAdapter<Note> {

    public CustomAdapterNote(@NonNull Context context, int resource, @NonNull List<Note> objects) {
        super(context, resource, objects);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = null;
        //inflate layout
        if (view == null) {
            // Khởi tạo đối tượng LayoutInflater
            LayoutInflater inflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(R.layout.my_list_note, parent, false); //với layout_my_list_item là cái sườn để ráp dô listview
        }
        //view holder
        TextView note_title = view.findViewById(R.id.note_title_view);
        TextView note_time = view.findViewById(R.id.note_time);
        TextView note_content = view.findViewById(R.id.note_content_view);
        ImageView note_img = view.findViewById(R.id.note_img);

        if (view != null) {
            Glide.with(getContext()).load(MainActivity.list_note.get(position).getImg()).into(note_img);
            note_title.setText(MainActivity.list_note.get(position).getTitle());
            note_time.setText(MainActivity.list_note.get(position).getTime());
            note_content.setText(MainActivity.list_note.get(position).getContent());
        }
        return view;
    }
}
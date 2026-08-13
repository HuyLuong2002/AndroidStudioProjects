package com.example.Custom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.bumptech.glide.Glide;
import com.example.bt3.R;
import com.example.model.Gaming;

import java.util.ArrayList;
import java.util.List;

public class CustomAdapter extends ArrayAdapter<Gaming> {
    public ArrayList<Gaming> list = new ArrayList();
    public CustomAdapter(@NonNull Context context, int resource, @NonNull List<Gaming> objects) {
        super(context, resource, objects);
        this.list = (ArrayList<Gaming>) objects;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = null;
        //inflate Layout
        if(view == null){
            LayoutInflater inflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(R.layout.item_name, parent, false);
        }
        // View holder
        ImageView imageView = view.findViewById(R.id.imageIcon);
        TextView textView = view.findViewById(R.id.NameLink);

        if(view != null){
            Glide.with(getContext()).load(list.get(position).getImage()).into(imageView);
            textView.setText(list.get(position).getTitle());
        }
        return view;
    }
}

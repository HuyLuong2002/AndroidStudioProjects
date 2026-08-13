package com.example.bai2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class CustomAdpater extends BaseAdapter {
    Context context;
    ArrayList<Info> listNew;
    LayoutInflater inflater;

    public CustomAdpater(Context ctx, ArrayList<Info> listNew) {
        this.context = ctx;
        this.listNew = listNew;
        inflater = LayoutInflater.from(ctx);
    }

    @Override
    public int getCount() {
        return listNew.size();
    }

    @Override
    public Object getItem(int position) {
        return listNew.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.list_news, null);
        TextView txttitle = (TextView) convertView.findViewById(R.id.title);
        TextView txtdescription = (TextView) convertView.findViewById(R.id.subtitle);
        Button btnView = (Button) convertView.findViewById(R.id.btnView);
        btnView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newUrl = listNew.get(position).getLink();
                Intent intent = new Intent(context, DetailActivity.class);
                intent.putExtra("link", newUrl);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });
        txttitle.setText(listNew.get(position).getTitle());
        txtdescription.setText(listNew.get(position).getDescription());

        return convertView;
    }
}

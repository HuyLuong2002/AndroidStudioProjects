package com.example.assignment4;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

public class PhotoActivity extends AppCompatActivity {
    private TextView tv_represent_location_photo, tv_represent_office_photo, tv_represent_name_photo;
    private ImageView iv_represent_img_photo;
    private RelativeLayout rl_photo_layout;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_photo);

        Intent intent = getIntent();
        String location = intent.getStringExtra("location");
        String office = intent.getStringExtra("office");
        String name = intent.getStringExtra("name");
        String img_link = intent.getStringExtra("img_link");
        String party = intent.getStringExtra("party");


        tv_represent_location_photo = findViewById(R.id.represent_location_photo);
        tv_represent_office_photo = findViewById(R.id.represent_office_photo);
        tv_represent_name_photo = findViewById(R.id.represent_name_photo);
        iv_represent_img_photo = findViewById(R.id.represent_img_photo);
        rl_photo_layout = findViewById(R.id.photo_relative_layout);

        tv_represent_location_photo.setText(location);
        tv_represent_office_photo.setText(office);
        tv_represent_name_photo.setText(name);
        if (img_link != null) {
            Picasso picasso = new Picasso.Builder(PhotoActivity.this).listener(new Picasso.Listener() {
                @Override
                public void onImageLoadFailed(Picasso picasso, Uri uri, Exception exception) {
                    final String changedUrl = img_link.replace("http:",
                            "https:");
                    picasso.load(changedUrl)
                            .error(R.drawable.broken_image)
                            .placeholder(R.drawable.placeholder)
                            .into(iv_represent_img_photo);
                }
            }).build();
            picasso.load(img_link)
                    .error(R.drawable.broken_image)
                    .placeholder(R.drawable.placeholder)
                    .into(iv_represent_img_photo);
        } else {
            Picasso.get().load((String) null)
                    .error(R.drawable.broken_image)
                    .placeholder(R.drawable.missing)
                    .into(iv_represent_img_photo);
        }

        if(party.equals("Republican Party")) {
            rl_photo_layout.setBackgroundColor(Color.rgb(0,0,255));
        } else if(party.equals("Democratic Party")) {
            rl_photo_layout.setBackgroundColor(Color.rgb(255,0,0));
        } else {
            rl_photo_layout.setBackgroundColor(Color.rgb(0,0,0));
        }

    }
}

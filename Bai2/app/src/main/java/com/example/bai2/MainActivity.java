package com.example.bai2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private Call<RSSFeed> call;
    private ArrayList<Info> listNew;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listNew = new ArrayList<>();
        ListView listView = (ListView) findViewById(R.id.customListView);

        Button btnLoad = findViewById(R.id.btnLoad);

        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText edtRSSLink = findViewById(R.id.edtRSSLink);
                String url = edtRSSLink.getText().toString();

                VNExpressAPI vnExpressAPI = RetrofitClient.getClient().create(VNExpressAPI.class);
                call = vnExpressAPI.getRSSFeed(url);
                    call.enqueue(new Callback<RSSFeed>() {
                        @Override
                    public void onResponse(Call<RSSFeed> call, Response<RSSFeed> response) {
                        if (response.isSuccessful()) {
                            RSSFeed rssFeed = response.body();
                            if (rssFeed != null && rssFeed.channel != null) {
                                for (RSSItem item : rssFeed.channel.item) {
                                    Info info = new Info(item.title,item.description,item.link);
                                    System.out.println(item.title);
                                    listNew.add(info);
                                }
                                CustomAdpater arrayAdapter = new CustomAdpater(getApplicationContext(), listNew);
                                listView.setAdapter(arrayAdapter);
                            } else {
                                System.out.println("RSS Feed or Channel is null");
                            }
                        } else {
                            System.out.println("Response is not successful: " + response.code());
                        }
                    }

                    @Override
                    public void onFailure(Call<RSSFeed> call, Throwable t) {
                        // Xử lý khi gặp lỗi kết nối
                        System.out.println(t.getCause());
                        call.cancel();
                    }
                });


            }
        });


    }

}
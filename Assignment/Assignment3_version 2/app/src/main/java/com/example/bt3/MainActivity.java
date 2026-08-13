package com.example.bt3;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.Custom.CustomAdapter;
import com.example.model.Gaming;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Gaming> listMobile = null;
    private ArrayList<Gaming> listPCGaming = null;
    private ArrayList<Gaming> listPlayStation = null;

    private ArrayList<String> listUrl = null;

    private String urlMobile = "https://www.realwire.com/rss/?id=179&row=&view=Synopsis";
    private String urlPCGaming = "https://www.realwire.com/rss/?id=183&row=&view=Synopsis";
    private String urlPlayStation = "https://www.realwire.com/rss/?id=184&row=&view=Synopsis";
    private static int index = 1;
    private ListView listView;
    private CustomAdapter customAdapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listMobile = new ArrayList<>();
        listPCGaming = new ArrayList<>();
        listPlayStation = new ArrayList<>();

        listView = findViewById(R.id.ListView1);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        listUrl = new ArrayList<>();

        listUrl.add(urlMobile);
        listUrl.add(urlPlayStation);
        listUrl.add(urlPCGaming);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (index == 1) {
                    // mở web bằng trình duyệt của điện thoại qua intent
                    Uri uri = Uri.parse(listMobile.get(position).getLink());
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    startActivity(intent);
                } else if (index == 2) {
                    Uri uri = Uri.parse(listPlayStation.get(position).getLink());
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    startActivity(intent);
                } else if (index == 3) {
                    Uri uri = Uri.parse(listPCGaming.get(position).getLink());
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    startActivity(intent);
                }
            }
        });


        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                switch (menuItem.getItemId()) {
                    case R.id.page_1:
                        index = 1;
                        System.out.println(listMobile);
                        customAdapter = new CustomAdapter(MainActivity.this, android.R.layout.simple_list_item_1, listMobile);
                        listView.setAdapter(customAdapter);
                        return true;
                    case R.id.page_2:
                        index = 2;
                        customAdapter = new CustomAdapter(MainActivity.this, android.R.layout.simple_list_item_1, listPlayStation);
                        listView.setAdapter(customAdapter);
                        return true;
                    case R.id.page_3:
                        index = 3;
                        customAdapter = new CustomAdapter(MainActivity.this, android.R.layout.simple_list_item_1, listPCGaming);
                        listView.setAdapter(customAdapter);
                        return true;
                }
                return false;
            }
        });

        new ProcessInBackground().execute();
    }


    public InputStream getInputStream(URL url) {
        try {
            return url.openConnection().getInputStream();
        } catch (IOException e) {
            Log.e("Exception", e.toString());
            return null;
        }
    }

    // dùng
    public class ProcessInBackground extends AsyncTask<Integer, Void, Exception> {

        ProgressDialog progressDialog = new ProgressDialog(MainActivity.this);
        Exception exception = null;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog.setMessage("Busy loading rss feed...please wait...");
            progressDialog.show();

        }

        @Override
        protected Exception doInBackground(Integer... integers) {
            try {
                for (String dataUrl : listUrl) {
                    // chuyển string thành url
                    URL url = new URL(dataUrl);
                    XmlPullParserFactory factory = XmlPullParserFactory.newInstance();

                    factory.setNamespaceAware(false);

                    XmlPullParser xpp = factory.newPullParser();

                    // Set kết nối
                    xpp.setInput(getInputStream(url), "UTF_8");

                    int eventType = xpp.getEventType();

                    if (url.toString().equals("https://www.realwire.com/rss/?id=179&row=&view=Synopsis")) {
                        handleData(listMobile,eventType,xpp, false);
                    }
                    if(url.toString().equals("https://www.realwire.com/rss/?id=184&row=&view=Synopsis")){
                        handleData(listPlayStation,eventType,xpp, false);
                    }
                    if(url.toString().equals("https://www.realwire.com/rss/?id=183&row=&view=Synopsis")){
                        handleData(listPCGaming,eventType,xpp, false);
                    }
                }
            } catch (MalformedURLException e) {
                exception = e;
            } catch (XmlPullParserException e) {
                exception = e;
            } catch (IOException e) {
                exception = e;
            }
            // lấy exception truyền cho PostExecute
            return exception;
        }


        @Override
        protected void onPostExecute(Exception s) {
            super.onPostExecute(s);

            customAdapter = new CustomAdapter(MainActivity.this, R.layout.item_name, listMobile);
            listView.setAdapter(customAdapter);

            progressDialog.dismiss();
        }
    }

    public void handleData(ArrayList<Gaming> list, int eventType, XmlPullParser xpp, boolean insideItem) throws XmlPullParserException, IOException {
        while (eventType != XmlPullParser.END_DOCUMENT) {
            if (eventType == XmlPullParser.START_TAG) {
                if(xpp.getName().equals("item")) {
                    insideItem = true;
                }
                if(insideItem == true) {
                    xpp.nextTag();
                    if(xpp.getName().equals("title")){
                        Gaming travel = new Gaming();
                        travel.setTitle(xpp.nextText());
                        xpp.nextTag();
                        if(xpp.getName().equals("link")) {
                            travel.setLink(xpp.nextText());
                        }
                        xpp.nextTag();
                        if(xpp.getName().equals("enclosure")){
                            travel.setImage(xpp.getAttributeValue(0));
                        }
                        list.add(travel);
                        insideItem = false;
                    }
                }
            }
            eventType = xpp.next();
        }
    }

}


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
import com.example.model.Travel;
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

    private ArrayList<Travel> listTravel = null;
    private ArrayList<Travel> listGreenTravel = null;
    private ArrayList<Travel> listBusinessTravel = null;

    private ArrayList<String> listUrl = null;

    private String urlTravel = "https://www.realwire.com/rss/?id=503&row=&view=Synopsis";
    private String urlGreenTravel = "https://www.realwire.com/rss/?id=414&row=&view=Synopsis";
    private String urlBusinessTravel = "https://www.realwire.com/rss/?id=748&row=&view=Synopsis";
    private static int index = 1;
    private ListView listView;
    private CustomAdapter customAdapter;
    private BottomNavigationView bottomNavigationView;
    public static ArrayList<Travel> list_link = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listTravel = new ArrayList<>();
        listGreenTravel = new ArrayList<>();
        listBusinessTravel = new ArrayList<>();

        listView = findViewById(R.id.ListView1);
        customAdapter = new CustomAdapter(this, R.layout.item_name, list_link);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        listUrl = new ArrayList<>();

        listUrl.add(urlTravel);
        listUrl.add(urlBusinessTravel);
        listUrl.add(urlGreenTravel);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (index == 1) {
                    // mở web bằng trình duyệt của điện thoại qua intent
                    Uri uri = Uri.parse(listTravel.get(position).getLink());
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    startActivity(intent);
                } else if (index == 2) {
                    Uri uri = Uri.parse(listBusinessTravel.get(position).getLink());
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    startActivity(intent);
                } else if (index == 3) {
                    Uri uri = Uri.parse(listGreenTravel.get(position).getLink());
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
                        System.out.println(listTravel);
                        customAdapter = new CustomAdapter(MainActivity.this, android.R.layout.simple_list_item_1, listTravel);
                        listView.setAdapter(customAdapter);
                        return true;
                    case R.id.page_2:
                        index = 2;
                        customAdapter = new CustomAdapter(MainActivity.this, android.R.layout.simple_list_item_1, listBusinessTravel);
                        listView.setAdapter(customAdapter);
                        return true;
                    case R.id.page_3:
                        index = 3;
                        customAdapter = new CustomAdapter(MainActivity.this, android.R.layout.simple_list_item_1, listGreenTravel);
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
//            progressDialog.setMessage("Busy loading rss feed...please wait...");
//            progressDialog.show();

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

                    boolean insideItem = false;

                    int eventType = xpp.getEventType();

                    // duyệt tới cuối xml
                    while (eventType != XmlPullParser.END_DOCUMENT) {
                        Travel travel = new Travel();
                        Travel bussiness_travel = new Travel();
                        Travel green_travel = new Travel();
                        if (eventType == XmlPullParser.START_TAG) {
                            if (xpp.getName().equalsIgnoreCase("item")) {
                                insideItem = true;
                            }
                            if (xpp.getName().equalsIgnoreCase("title")) {
                                if (insideItem) {
                                    if (dataUrl.equals("https://www.realwire.com/rss/?id=503&row=&view=Synopsis")) {
                                        travel.setTitle(xpp.nextText());
                                    } else if (dataUrl.equals("https://www.realwire.com/rss/?id=748&row=&view=Synopsis")) {
                                        bussiness_travel.setTitle(xpp.nextText());
                                    } else if (dataUrl.equals("https://www.realwire.com/rss/?id=414&row=&view=Synopsis")) {
                                        green_travel.setTitle(xpp.nextText());
                                    }
                                }
                            }
                            if (xpp.getName().equalsIgnoreCase("link")) {
                                if (insideItem) {
                                    if (dataUrl.equals("https://www.realwire.com/rss/?id=503&row=&view=Synopsis")) {
                                        travel.setLink(xpp.nextText());
                                    } else if (dataUrl.equals("https://www.realwire.com/rss/?id=748&row=&view=Synopsis")) {
                                        bussiness_travel.setLink(xpp.nextText());
                                    } else if (dataUrl.equals("https://www.realwire.com/rss/?id=414&row=&view=Synopsis")) {
                                        green_travel.setLink(xpp.nextText());
                                    }
                                }
                            }
                            if (xpp.getName().equalsIgnoreCase("enclosure")) {
                                if (insideItem) {
                                    if (dataUrl.equals("https://www.realwire.com/rss/?id=503&row=&view=Synopsis")) {
                                        travel.setImage(xpp.getAttributeValue(0));
                                    } else if (dataUrl.equals("https://www.realwire.com/rss/?id=748&row=&view=Synopsis")) {
                                        bussiness_travel.setImage(xpp.getAttributeValue(0));
                                    } else if (dataUrl.equals("https://www.realwire.com/rss/?id=414&row=&view=Synopsis")) {
                                        green_travel.setImage(xpp.getAttributeValue(0));
                                    }
                                }
                            }
                        } else if (eventType == XmlPullParser.END_TAG && xpp.getName().equalsIgnoreCase("item")) {
                            insideItem = false;
                        }

                        if(travel.getTitle() != null && travel.getLink() != null && travel.getImage() != null)
                            listTravel.add(travel);
                        if(bussiness_travel.getTitle() != null && bussiness_travel.getLink() != null && bussiness_travel.getImage() != null)
                            listBusinessTravel.add(bussiness_travel);
                        if(green_travel.getTitle() != null && green_travel.getLink() != null && green_travel.getImage() != null)
                            listGreenTravel.add(green_travel);
                        eventType = xpp.next();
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

            customAdapter = new CustomAdapter(MainActivity.this, R.layout.item_name, listTravel);
            listView.setAdapter(customAdapter);

            progressDialog.dismiss();
        }
    }
}


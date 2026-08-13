package com.example.assignment4;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Cache;
import com.android.volley.Network;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.BasicNetwork;
import com.android.volley.toolbox.DiskBasedCache;
import com.android.volley.toolbox.JsonObjectRequest;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import custom.CustomHurlStack;
import model.Address;
import model.Channel;
import model.Representative;

public class OfficialActivity extends AppCompatActivity implements View.OnClickListener {
    public ArrayList<Representative> listRepresentative = new ArrayList<>();
    private TextView tv_represent_office, tv_represent_name, tv_represent_party, tv_represent_location;
    private TextView tv_represent_address_value, tv_represent_phone_value, tv_represent_email_value;
    private TextView tv_represent_website_value;
    private ImageView iv_represent_img;
    private ImageView iv_represent_facebook, iv_represent_googlePlus, iv_represent_twitter, iv_represent_youtube;
    private RelativeLayout rl_official_layout;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_official);
        //Get MainActivity intent value
        Intent intent = getIntent();
        String ocdId = intent.getStringExtra("ocdId");
        ocdId = ocdId.replaceAll("/", "%2F");
        ocdId = ocdId.replaceAll(":", "%3A");
        //Get id
        tv_represent_location = findViewById(R.id.represent_location);
        tv_represent_office = findViewById(R.id.represent_office);
        tv_represent_name = findViewById(R.id.represent_name);
        tv_represent_party = findViewById(R.id.represent_party);
        tv_represent_address_value = findViewById(R.id.represent_address_value);
        tv_represent_phone_value = findViewById(R.id.represent_phone_value);
        tv_represent_email_value = findViewById(R.id.represent_email_value);
        tv_represent_website_value = findViewById(R.id.represent_website_value);
        iv_represent_img = findViewById(R.id.represent_img);
        iv_represent_facebook = findViewById(R.id.represent_facebook);
        iv_represent_googlePlus = findViewById(R.id.represent_googlePlus);
        iv_represent_twitter = findViewById(R.id.represent_twitter);
        iv_represent_youtube = findViewById(R.id.represent_youtube);
        rl_official_layout = findViewById(R.id.official_relative_layout);

        //hind view icon channel
        iv_represent_facebook.setVisibility(View.INVISIBLE);
        iv_represent_googlePlus.setVisibility(View.INVISIBLE);
        iv_represent_twitter.setVisibility(View.INVISIBLE);
        iv_represent_youtube.setVisibility(View.INVISIBLE);

        iv_represent_img.setOnClickListener(this);
        iv_represent_facebook.setOnClickListener(this);
        iv_represent_googlePlus.setOnClickListener(this);
        iv_represent_twitter.setOnClickListener(this);
        iv_represent_youtube.setOnClickListener(this);

        loadRepresentatives(ocdId);


    }

    public void loadRepresentatives(String ocdId) {
        listRepresentative.clear();
        RequestQueue requestQueue;
        String url = "https://civicinfo.googleapis.com/civicinfo/v2/representatives/" + ocdId + "?key=" + MainActivity.API_KEY;
        // Instantiate the cache
        Cache cache = new DiskBasedCache(getCacheDir());

        // Set up the network to use HttpURLConnection as the HTTP client.
        Network network = new BasicNetwork(new CustomHurlStack());
        // Instantiate the RequestQueue with the cache and network.
        requestQueue = new RequestQueue(cache, network);

        // Start the queue
        requestQueue.start();

        // Formulate the request and handle the response.
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                try {
                    // kiểm tra dữ liệu của nghị sĩ
                    if(response.has("officials") == true) {
                        JSONArray jsonArray_officials = response.getJSONArray("officials");
                        JSONArray jsonArray_offices = response.getJSONArray("offices");
                        // lấy dữ liệu tại vị trí 0
                        response = jsonArray_offices.getJSONObject(0);
                        String name_office = response.getString("name");
                        for (int i = 0; i < jsonArray_officials.length(); i++) {
                            Representative representative = new Representative();

                            response = jsonArray_officials.getJSONObject(i);
                            //name office
                            representative.setNameOffice(name_office);
                            //name official
                            representative.setNameOfficial(response.getString("name"));
                            //address
                            if (response.has("address") == true) {
                                // cấp phát mảng address
                                Address[] addresses = new Address[response.getJSONArray("address").length()];
                                for (int j = 0; j < addresses.length; j++) {
                                    JSONObject jsonObject = response.getJSONArray("address").getJSONObject(j);
                                    // cấp phát đối tượng j
                                    addresses[j] = new Address();
                                    addresses[j].setLine1(jsonObject.get("line1").toString());
                                    if (jsonObject.has("line2") == true)
                                        addresses[j].setLine2(jsonObject.get("line2").toString());
                                    if (jsonObject.has("line3") == true)
                                        addresses[j].setLine3(jsonObject.get("line3").toString());
                                    addresses[j].setCity(jsonObject.get("city").toString());
                                    addresses[j].setState(jsonObject.get("state").toString());
                                    addresses[j].setZip(jsonObject.get("zip").toString());
                                }
                                representative.setAddress(addresses);
                            }

                            //party
                            representative.setParty(response.getString("party"));
                            //phone, mảng giá trị phones
                            String[] phones = new String[response.getJSONArray("phones").length()];
                            for (int j = 0; j < phones.length; j++) {
                                phones[j] = response.getJSONArray("phones").get(j).toString();
                            }
                            representative.setPhone(phones);
                            //url
                            String[] url = new String[response.getJSONArray("urls").length()];
                            for (int j = 0; j < url.length; j++) {
                                url[j] = response.getJSONArray("urls").get(j).toString();
                            }
                            representative.setUrl(url);
                            //image
                            if (response.has("photoUrl") == true)
                                representative.setImage(response.getString("photoUrl"));
                            //emails
                            String[] emails = new String[response.getJSONArray("emails").length()];
                            for (int j = 0; j < emails.length; j++) {
                                emails[j] = response.getJSONArray("emails").get(j).toString();
                            }
                            representative.setEmail(emails);
                            //channel
                            if (response.has("channels") == true) {
                                // Tạo mảng Channel
                                Channel[] channels = new Channel[response.getJSONArray("channels").length()];
                                for (int j = 0; j < channels.length; j++) {
                                    JSONObject jsonObject = response.getJSONArray("channels").getJSONObject(j);
                                    channels[j] = new Channel();
                                    channels[j].setId(jsonObject.get("id").toString());
                                    channels[j].setType(jsonObject.get("type").toString());
                                }
                                representative.setChannels(channels);
                            }
                            listRepresentative.add(representative);
                        }

                        for (Representative representative : listRepresentative) {
                            String email = "";
                            String address = "";
                            if(representative.getAddress() != null) {
                                address = representative.getAddress()[0].getLine1() + " " + representative.getAddress()[0].getLine2() + " " + representative.getAddress()[0].getLine3() + " " + representative.getAddress()[0].getCity();
                                address = address.replace("null","");
                                address = address.replace("\\s","");
                            }
                            String location = representative.getAddress()[0].getCity() + ", " + representative.getAddress()[0].getState() + " " + representative.getAddress()[0].getZip();
                            tv_represent_location.setText(location);
                            tv_represent_office.setText(representative.getNameOffice());
                            tv_represent_name.setText(representative.getNameOfficial());
                            tv_represent_party.setText(representative.getParty());
                            //Kiểm tra đảng phái
                            if(representative.getParty().equals("Republican Party")) {
                                rl_official_layout.setBackgroundColor(Color.rgb(0,0,255));
                            } else if(representative.getParty().equals("Democratic Party")) {
                                rl_official_layout.setBackgroundColor(Color.rgb(255,0,0));
                            } else {
                                rl_official_layout.setBackgroundColor(Color.rgb(0,0,0));
                            }
                            tv_represent_address_value.setText(address);
                            tv_represent_phone_value.setText(representative.getPhone()[0]);
                            for (int i = 0; i < representative.getEmail().length; i++) {
                                if (representative.getEmail()[i].equals("")) {
                                    email = "No Data Provided";
                                } else {
                                    email = email + representative.getEmail()[i] + ", ";
                                }
                            }
                            tv_represent_email_value.setText(email);
                            for (int i = 0; i < representative.getUrl().length; i++) {
                                tv_represent_website_value.setText(representative.getUrl()[i]);
                            }

                            //Xử lý set view cho icon channel
                            if (representative.getChannels() != null) {
                                for (int j = 0; j < representative.getChannels().length; j++) {
                                    switch (representative.getChannels()[j].getType()) {
                                        case "Facebook":
                                            iv_represent_facebook.setVisibility(View.VISIBLE);
                                            break;
                                        case "Twitter":
                                            iv_represent_twitter.setVisibility(View.VISIBLE);
                                            break;
                                        case "Youtube":
                                            iv_represent_youtube.setVisibility(View.VISIBLE);
                                            break;
                                        case "GooglePlus":
                                            iv_represent_googlePlus.setVisibility(View.VISIBLE);
                                            break;
                                    }
                                }
                            }


                            if (representative.getImage() != null) {
                                // glide hình ảnh, dùng Builder để tạo object
                                Picasso picasso = new Picasso.Builder(OfficialActivity.this).listener(new Picasso.Listener() {
                                    @Override
                                    public void onImageLoadFailed(Picasso picasso, Uri uri, Exception exception) {
                                        final String changedUrl = representative.getImage().replace("http:",
                                                "https:");
                                        picasso.load(changedUrl)
                                                .error(R.drawable.broken_image)
                                                .placeholder(R.drawable.placeholder)
                                                .into(iv_represent_img);
                                    }
                                }).build();
                                // thay url là https
                                picasso.load(representative.getImage())
                                        .error(R.drawable.broken_image)
                                        .placeholder(R.drawable.placeholder)
                                        .into(iv_represent_img);
                            } else {
                                // lấy hình ảnh fail
                                Picasso.get().load(representative.getImage())
                                        .error(R.drawable.broken_image)
                                        .placeholder(R.drawable.missing)
                                        .into(iv_represent_img);
                            }
                        }
                    }
                    else {
                        Toast.makeText(OfficialActivity.this, "No representative data", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(OfficialActivity.this, "Lỗi đọc api Representative", Toast.LENGTH_SHORT).show();
            }
        });
        // Add the request to the RequestQueue.
        requestQueue.add(jsonObjectRequest);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.represent_img) {
            Intent intent = new Intent(OfficialActivity.this, PhotoActivity.class);
            intent.putExtra("location", tv_represent_location.getText().toString());
            intent.putExtra("office", tv_represent_office.getText().toString());
            intent.putExtra("name", tv_represent_name.getText().toString());
            intent.putExtra("party", tv_represent_party.getText().toString());
            for (Representative representative : listRepresentative) {
                intent.putExtra("img_link", representative.getImage());
            }
            startActivity(intent);
        } else if (v.getId() == R.id.represent_facebook) {
            linkToFacebook();
        } else if (v.getId() == R.id.represent_googlePlus) {
            linkToGooglePlus();

        } else if (v.getId() == R.id.represent_youtube) {
            linkToYoutube();

        } else if (v.getId() == R.id.represent_twitter) {
            linkToTwitter();
        }
    }

    public void linkToFacebook() {
        for (Representative representative : listRepresentative) {
            for (int i = 0; i < representative.getChannels().length; i++) {
                if (representative.getChannels()[i].getType().equals("Facebook")) {
                    String facebook_url = "https://www.facebook.com/" + representative.getChannels()[i].getId();
                    String urlToUse;

                    PackageManager packageManager = getPackageManager();
                    try {
                        int versionCode = packageManager.getPackageInfo("com.facebook.katana", 0).versionCode;
                        if (versionCode >= 3002850) { //newer versions of fb app
                            urlToUse = "fb://facewebmodal/f?href=" + facebook_url;
                        } else { //older versions of fb app
                            urlToUse = "fb://page/" + representative.getChannels()[i].getType();

                        }

                    } catch (PackageManager.NameNotFoundException e) {
                        urlToUse = facebook_url;
                    }
                    Intent facebookIntent = new Intent(Intent.ACTION_VIEW);
                    facebookIntent.setData(Uri.parse(urlToUse));
                    startActivity(facebookIntent);
                }
            }
        }
    }

    public void linkToTwitter() {
        Intent intent = null;
        for (Representative representative : listRepresentative) {
            for (int i = 0; i < representative.getChannels().length; i++) {
                if (representative.getChannels()[i].getType().equals("Twitter")) {
                    String name = representative.getChannels()[i].getId();
                    try {
                        // get the Twitter app if possible
                        getPackageManager().getPackageInfo("com.twitter.android", 0);
                        intent = new Intent(Intent.ACTION_VIEW,
                                Uri.parse("twitter://user?screen_name=" + name));
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    } catch (Exception e) {
                        // no Twitter app, revert to browser
                        intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com/" +
                                name));
                    }
                    startActivity(intent);
                }
            }
        }
    }

    public void linkToGooglePlus() {
        for (Representative representative : listRepresentative) {
            for (int i = 0; i < representative.getChannels().length; i++) {
                if (representative.getChannels()[i].getType().equals("GooglePlus")) {
                    String name = representative.getChannels()[i].getId();
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setClassName("com.google.android.apps.plus",
                                "com.google.android.apps.plus.phone.UrlGatewayActivity");
                        intent.putExtra("customAppUri", name);
                        startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://plus.google.com/" + name)));
                    }
                }
            }
        }
    }

    public void linkToYoutube() {
        Intent intent = null;
        for (Representative representative : listRepresentative) {
            for (int i = 0; i < representative.getChannels().length; i++) {
                if (representative.getChannels()[i].getType().equals("Youtube")) {
                    String name = representative.getChannels()[i].getId();
                    try {
                        intent = new Intent(Intent.ACTION_VIEW);
                        intent.setPackage("com.google.android.youtube");
                        intent.setData(Uri.parse("https://www.youtube.com/" + name));
                        startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/" + name)));
                    }
                }
            }
        }
    }
}

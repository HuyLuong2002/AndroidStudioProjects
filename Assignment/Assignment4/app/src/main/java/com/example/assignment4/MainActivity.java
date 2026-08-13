package com.example.assignment4;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Cache;
import com.android.volley.Network;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.BasicNetwork;
import com.android.volley.toolbox.DiskBasedCache;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import custom.CustomAdapterDivision;
import custom.CustomHurlStack;
import model.Division;

public class MainActivity extends AppCompatActivity {

    public static final String API_KEY = "AIzaSyArDUl0ZIuOiXvBiGKM5x769hySeuTfYYI";
    private ArrayList<Division> listDivision = new ArrayList<>();
    private ListView listView;
    private CustomAdapterDivision customAdapterDivision = null;
    private int zipCode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listDivision);
        boolean checkNetwork= checkInternetCConnection();
        if(checkNetwork == false) {
            Intent intent = new Intent(MainActivity.this, NoInternetActivity.class);
            intent.putExtra("location", "No Data For Location");
            startActivity(intent);
            finish();
        } else {
            loadDivision("1");
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    String ocdId = listDivision.get(position).getOcdId();
                    Intent intent = new Intent(MainActivity.this, OfficialActivity.class);
                    intent.putExtra("ocdId", ocdId);
                    startActivity(intent);
                }
            });
        }


    }

    public void loadDivision(String id) {
        listDivision.clear();
        RequestQueue requestQueue;
        String url = "https://civicinfo.googleapis.com/civicinfo/v2/divisions?query=" + id + "&key=" + API_KEY;
        // Instantiate the cache, lấy dữ diệu trong phạm vi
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
                    JSONArray jsonArray = response.getJSONArray("results");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        Division division = new Division();
                        response = jsonArray.getJSONObject(i);
                        division.setOcdId(response.getString("ocdId"));
                        division.setOcdName(response.getString("name"));
                        // fix cứng list
                        listDivision.add(division);
                    }
                    customAdapterDivision = new CustomAdapterDivision(MainActivity.this, R.layout.my_list_division, listDivision);
                    listView.setAdapter(customAdapterDivision);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(MainActivity.this, "Lỗi đọc api Division", Toast.LENGTH_SHORT).show();
            }
        });
        // Add the request to the RequestQueue.
        requestQueue.add(jsonObjectRequest);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_search:
                AlertDialog.Builder builder = new AlertDialog.Builder(this);

                LayoutInflater inflater = this.getLayoutInflater();

                View view = inflater.inflate(R.layout.dialog_search, null);
                builder.setView(view);

                EditText editText = view.findViewById(R.id.edit_zipcode);

                builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        zipCode = Integer.parseInt(editText.getText().toString().trim());
                        loadDivision(String.valueOf(zipCode));
                    }
                });
                builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                builder.create().show();
                break;
            case R.id.menu_about:
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
                break;

        }
        return super.onOptionsItemSelected(item);
    }

    public boolean checkInternetCConnection() {
        boolean connected = false;
        ConnectivityManager connectivityManager = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        if(connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED ||
                connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED) {
            //we are connected to a network
            connected = true;
        }
        else
            connected = false;
        return connected;
    }
}
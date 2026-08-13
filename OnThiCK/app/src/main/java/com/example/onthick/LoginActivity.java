package com.example.onthick;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class LoginActivity extends AppCompatActivity {
    private final String User = "admin";
    private final String Password = "123";
    private TextView edtUser, edtPassword;
    private Button btLogin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUser = (TextView) findViewById(R.id.edtUser);
        edtPassword = (TextView) findViewById(R.id.edtPassword);
        btLogin = (Button) findViewById(R.id.btLogin);
        btLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = edtUser.getText().toString();
                String password = edtPassword.getText().toString();
                if(user.equals(User) && password.equals(Password)) {
                    Intent secondActivity = new Intent(LoginActivity.this, SecondActivity.class);
                    secondActivity.putExtra("user", user);
                    startActivity(secondActivity);
                    finish();
                }
            }
        });
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case R.id.menu_gioi_thieu:
                AlertDialog.Builder builder = new AlertDialog.Builder(this);

                builder.setTitle("Nội dung");
                builder.setMessage("Ứng dụng so sánh kết quả so sánh hai số - 841461");

                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builder.create().show();
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
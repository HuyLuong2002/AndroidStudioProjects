package com.example.savadata_example;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView txtUser = (TextView) findViewById(R.id.txtUser);
        TextView txtPass = (TextView) findViewById(R.id.txtPass);
        CheckBox chkGhiNho = (CheckBox) findViewById(R.id.checkGhiNho);
        Button btnDangNhap = (Button) findViewById(R.id.btnDangNhap);
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // lưu trạng thái
                savingPreferences();
                // Đóng màn hình hiện tại
                finish();
                Intent intent = new Intent(MainActivity.this, LoginSuccessActivity.class);
                // truyền dữ liệu qua màn hình mới
                intent.putExtra("user", txtUser.getText().toString());
                startActivity(intent);
                // Mở màn hình mới
            }
        });
    }
    @Override
    protected void onPause() {
        super.onPause();
        // gọi hàm lưu trạng thái
        savingPreferences();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // gọi hàm đọc trạng thái ở đây
        restoringPreferences();
    }

    private void restoringPreferences() {
        TextView txtUser = (TextView) findViewById(R.id.txtUser);
        TextView txtPass = (TextView) findViewById(R.id.txtPass);
        CheckBox chkGhiNho = (CheckBox) findViewById(R.id.checkGhiNho);
        SharedPreferences pre = this.getSharedPreferences("prefname", Context.MODE_PRIVATE);
        if(pre != null){
            // Lấy giá trị check ra, nếu không thấy thì giá trị mặc định là false
            boolean bchk = pre.getBoolean("checked", false);
            if(bchk) {
                // lấy user,pwd, nếu không thấy giá trị mặc định là rỗng
                String user = pre.getString("user", "admin");
                String pwd = pre.getString("pwd","123");
                txtUser.setText(user);
                txtPass.setText(pwd);
            }
            chkGhiNho.setChecked(bchk);
        }
    }
    private void savingPreferences() {
        TextView txtUser = (TextView) findViewById(R.id.txtUser);
        TextView txtPass = (TextView) findViewById(R.id.txtPass);
        CheckBox chkGhiNho = (CheckBox) findViewById(R.id.checkGhiNho);
        // Tạo đối tượng getSharedPreferences
        SharedPreferences pre = this.getSharedPreferences("prefname", Context.MODE_PRIVATE);
        // Tạo đối tượng Editor để lưu thay đổi
        SharedPreferences.Editor editor = pre.edit();
        // lưu trữ dữ liệu dạng key/value
        String user = txtUser.getText().toString();
        String pwd = txtPass.getText().toString();
        boolean bchk = chkGhiNho.isChecked();
        if(!bchk){
            // xóa mọi dữ liệu trước đó
            editor.clear();
        }
        else{
            // lưu vào editor
            editor.putString("user", user);
            editor.putString("pwd", pwd);
            editor.putBoolean("checked", bchk);
        }
        //Chấp nhận lưu xuống file
        editor.commit();
    }
}
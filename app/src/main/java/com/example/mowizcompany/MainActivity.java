package com.example.mowizcompany;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText edtEmail, edtPassword;
    DBhelper dbhelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
    }
    public void login(View v) { // ปุ่มล็อกอิน
        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            showinfo("Message", "กรุณากรอกอีเมลและรหัสผ่าน");
            return;
        }

        boolean isValid = dbhelper.checkLogin(email, password); // เรียกใช้เมธอดจากจาก DBhelper

        if (isValid) {
            String role = dbhelper.getRoleByEmail(email); // เรียกใช้เมธอดจากจาก DBhelper
            //---------------------------------------------------//
            //  ฝ่ายเบิกผลิต	Production Requisition Department	PRD
            //  ฝ่ายเติมสต๊อก	Inventory Replenishment Department	IRD
            //---------------------------------------------------//
            Intent i;
            if ("PRD".equals(role)) {
                i = new Intent(this, PRDActivity.class);
            } else if ("IRD".equals(role)) {
                i = new Intent(this, IRDActivity.class);
            } else {
                i = new Intent(this, PRDActivity.class); // รอเพิ่มบทบาทแอดมิน ในอนาคต // Default to PRD
            }

            i.putExtra("email", email);

            edtEmail.setText("");
            edtPassword.setText("");
            startActivity(i);

        } else {
            showinfo("Message", "อีเมลหรือรหัสผ่านไม่ถูกต้อง");
        }
    }
    public void register(View v){ // ปุ่มสมัครสมาชิก
        Intent i = new Intent(this, RegisterActivity.class);
        startActivity(i);
    }
    public void showinfo(String title,String msg) { // เมธอดแสดงกล่องข้อความ
        AlertDialog.Builder show = new AlertDialog.Builder(this);
        show.setCancelable(true);
        show.setTitle(title);
        show.setMessage(msg);
        show.show();
    }
}
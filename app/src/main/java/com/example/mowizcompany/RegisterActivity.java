package com.example.mowizcompany;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText edt_Name,edt_Lname,edt_Pass,edt_Conpass,edt_Tel,edt_Email;
    Spinner sp_Role;
    DBhelper dbhelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        dbhelper = new DBhelper(this);

        edt_Name = findViewById(R.id.edtName);
        edt_Lname = findViewById(R.id.edtLname);
        edt_Pass = findViewById(R.id.edtPassword);
        edt_Conpass = findViewById(R.id.edtCon_Password);
        edt_Tel = findViewById(R.id.edtTel);
        edt_Email = findViewById(R.id.edtEmail);

        sp_Role = findViewById(R.id.spRole);
    }
    public void register(View view) {
        String Name = edt_Name.getText().toString().trim();
        String Lname = edt_Lname.getText().toString().trim();
        String Pass = edt_Pass.getText().toString().trim();
        String Conpass = edt_Conpass.getText().toString().trim();
        String Tel = edt_Tel.getText().toString().trim();
        String Email = edt_Email.getText().toString().trim();
        String Role = sp_Role.getSelectedItem().toString();

        if (Name.isEmpty() || Lname.isEmpty() || Pass.isEmpty() || Conpass.isEmpty() ||
                Tel.isEmpty() || Email.isEmpty() || Role.isEmpty()) {
            showinfo("Message", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (!Pass.equals(Conpass)) {
            showinfo("Message", "รหัสผ่านต้องตรงกัน");
            return;
        }

        if (dbhelper.isEmailExists(Email)) { // เรียกใช้เมธอดจาก DBhelper //
            showinfo("Message", "อีเมลนี้ถูกใช้สมัครแล้ว กรุณาใช้อีเมลอื่น");
            return;
        }

        boolean inserted = dbhelper.insertData(Name, Lname, Pass, Tel, Email , Role);

        if (inserted) {
            ClearText();
            showinfo("Message", "สมัครสมาชิกสำเร็จ");
        } else {
            showinfo("Message", "ไม่สามารถเพิ่มข้อมูลได้");
        }
    }
    public void ClearText(){ // เคลียร์ข้อความ //
        edt_Name.setText("");
        edt_Lname.setText("");
        edt_Pass.setText("");
        edt_Conpass.setText("");
        edt_Tel.setText("");
        edt_Email.setText("");
    }
    public void showinfo(String title,String msg) { // แสดงกล่องข้อความ //
        AlertDialog.Builder show = new AlertDialog.Builder(this);
        show.setCancelable(true);
        show.setTitle(title);
        show.setMessage(msg);
        show.show();
    }
    public void clickHome(View view){ // ปุ่มกลับหน้าแรก //
        Intent i = new Intent(this, MainActivity.class);
        startActivity(i);
    }
}
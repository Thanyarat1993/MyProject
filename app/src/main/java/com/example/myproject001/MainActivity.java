package com.example.myproject001;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editTextUser, editTextPass;
    TextView textView;
    Button buttonLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editTextUser = findViewById(R.id.editUser);
        editTextPass = findViewById(R.id.editpassword);
        buttonLogin = findViewById(R.id.butlogin);
        //ตั้งค่าปุุ่มไว่สำหรับล็อคอิน
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // เรียกใช้ฟังก์ชันตรวจสอบการล็อกอินแบบ Hardcode
                loginWithoutDatabase();
            }
        });
    }
    private void loginWithoutDatabase() {
        String user = editTextUser.getText().toString().trim();
        String password = editTextPass.getText().toString().trim();
        if (user.startsWith("67")) {
            if (user.equals("6700000001") && password.equals("pass6767")) {
                Toast.makeText(this, "เข้าสู่ระบบสำหรับนิสิตสำเร็จ", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, menustudent.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "รหัสผู้ใช้หรือรหัสผ่านไม่ถูกต้อง", Toast.LENGTH_SHORT).show();
            }
        } else if (user.startsWith("01")) {
            if (user.equals("0100000001") && password.equals("pass0101")) {
                Toast.makeText(this, "เข้าสู่ระบบสำหรับอาจารย์สำเร็จ", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, menuTeacher.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "รหัสผู้ใช้หรือรหัสผ่านไม่ถูกต้อง", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "รูปแบบรหัสผู้ใช้ไม่ถูกต้อง", Toast.LENGTH_SHORT).show();
        }
    }
}



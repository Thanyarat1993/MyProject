package com.example.myproject001;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Submitanapplication extends AppCompatActivity {


    Button button14;
    Button button15;
    EditText editTextText;
    EditText editText13;
    TextView textView26;
    View view40;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_submitanapplication);
/*        try {*/
           /* button14 = findViewById(R.id.button14);
            button15 = findViewById(R.id.button15);
            editTextText = findViewById(R.id.editTextText);
            textView26 = findViewById(R.id.textView26);
            view40 = findViewById(R.id.view40);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error linking views. Check IDs.", Toast.LENGTH_LONG).show();
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if (button14 != null) {
            button14.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (editTextText != null) editTextText.setText("");
                    if (editText13 != null) editText13.setText("");
                    Toast.makeText(Submitanapplication.this, "ล้างข้อมูลแล้ว", Toast.LENGTH_SHORT).show();
                }
            });
        }
        if (button15 != null) {
            button15.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String name = "";
                    if (editTextText != null) {
                        name = editTextText.getText().toString();
                    }
                    if (name.isEmpty()) {
                        Toast.makeText(Submitanapplication.this, "กรุณากรอกชื่อ", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(Submitanapplication.this, "ยืนยันข้อมูล: " + name, Toast.LENGTH_SHORT).show();
                    }
                }
            });*/
/*
        }*/
    }
}

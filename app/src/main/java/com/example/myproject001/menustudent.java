package com.example.myproject001;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class menustudent extends AppCompatActivity {
    /*ImageButton butportfolio,imageButton,imageButton2,imageButton3;*/
    Button back;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menustudent);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        back = findViewById(R.id.back);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(menustudent.this,MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
        ImageButton portfolioButton = findViewById(R.id.butportfolio);
        ImageButton establishmentButton = findViewById(R.id.imageButton);
        ImageButton scheduleButton = findViewById(R.id.imageButton2);
        ImageButton evaluationButton = findViewById(R.id.imageButton3);

        portfolioButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(menustudent.this, "เปิดเมนู PortFolio", Toast.LENGTH_SHORT).show();
            }
        });
        establishmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(menustudent.this, "เปิดเมนู Establishment", Toast.LENGTH_SHORT).show();
            }
        });
        scheduleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(menustudent.this, "เปิดเมนู ตารางการนัดหมาย", Toast.LENGTH_SHORT).show();
            }
        });
        evaluationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(menustudent.this, "เปิดเมนู แบบฟอร์มการประเมิน", Toast.LENGTH_SHORT).show();
            }
        });
    }
}


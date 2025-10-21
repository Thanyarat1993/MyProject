package com.example.myproject001;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Commandmenu extends AppCompatActivity {

    ImageButton imgStudent,imgTeacher,imgEstablishment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
/*        setContentView(R.layout.activity_commandmenu);*/
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

           /* imgStudent = findViewById(R.id.imageButtonSutdent);
            imgTeacher = findViewById(R.id.imageButtonTeacher);
            imgEstablishment = findViewById(R.id.imageButtonEstablishment);
            imgStudent.setOnClickListener(v1 -> ){
                Intent intent = new Intent(Commandmenu.this,StudentActivity.class);
                startActivity(intent);
            };
            imgTeacher.setOnClickListener(v1 -> ){
                Intent intent = new Intent(MainActivity.this,TeacherActivity.class);
                startActivity(intent);
            };
        });imgEstablishment.setOnClickListener(v -> ){
            Intent intent = new Intent(MainActivity.this,EstablishmentActivity.class);*/
        });
    }
}
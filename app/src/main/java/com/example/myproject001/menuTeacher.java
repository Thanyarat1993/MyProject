package com.example.myproject001;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class menuTeacher extends AppCompatActivity {

    Button establishmentButton,back2Button;
    TextView textView;
   @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_teacher);
        back2Button=findViewById(R.id.comeback);
        back2Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(menuTeacher.this,MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
       /*establishmentButton = findViewById(R.id.imageButton9);
        establishmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(menuTeacher.this, Submitanapplication.class);
                startActivity(intent);

            }
        });*/


    }
}
package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.example.myact.R;

public class HomeSupervisore extends AppCompatActivity {

    ImageView menu;
    ImageView buttnavvisi,buttnconto;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_supervisore);

        menu=findViewById(R.id.menu);
        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openMenu();
            }
        });

        buttnavvisi=findViewById(R.id.imageavvisi);
        buttnavvisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                openTabellaAvvisi();

            }
        });
        buttnconto=findViewById(R.id.buttonconto);
        buttnconto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openTavoliConto();
            }
        });
    }

    private void openTavoliConto() {
        Intent intent=new Intent(this, TavoliConto.class);
        startActivity(intent);
    }

    private void openTabellaAvvisi() {
        Intent intent=new Intent(this, TabellaAvvisi.class);
        startActivity(intent);
    }

    private void openMenu() {
        Intent intent=new Intent(this, Menu.class);
        startActivity(intent);
    }
}
package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class HomeAddettoSala extends AppCompatActivity {

    ImageView ordinazioni,riepilogo,avvisi;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_addetto_sala);

        avvisi=findViewById(R.id.imgavvisi);
        avvisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openAvvisiDipendente();
            }
        });
        ordinazioni=findViewById(R.id.imageordinazioni);
        ordinazioni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openOrdinazioni();
            }
        });
        riepilogo=findViewById(R.id.imageriepilogo);
        riepilogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openRiepilogoOrd();
            }
        });
    }

    private void openRiepilogoOrd() {
        Intent intent=new Intent(this, Ordinazioni.class);
        startActivity(intent);
    }

    private void openAvvisiDipendente() {
        Intent intent=new Intent(this, AvvisiDipendente.class);
        startActivity(intent);

    }

    private void openOrdinazioni() {
        Intent intent=new Intent(this, Tavoli.class);
        startActivity(intent);
    }
}
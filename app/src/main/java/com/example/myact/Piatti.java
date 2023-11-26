package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Piatti extends AppCompatActivity {

    Button antipasti,primi,secondi,contorni,bevande,dessert,riepilogo;
    String a,b;

    TextView tipotavolo;
    public static final String TIPO="TIPO";
    String tipo;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_piatti);
        antipasti=findViewById(R.id.buttonantipastiord);
        antipasti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataAntipasti();
            }
        });

        tipotavolo=findViewById(R.id.tipotavolopiatti);
        Intent intent=getIntent();
        tipo=intent.getStringExtra(TIPO);
        tipotavolo.setText(tipo);

        riepilogo=findViewById(R.id.buttonopenriepilogo);
        riepilogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendTavolo();
            }
        });


    }

    private void sendTavolo() {
        b=tipotavolo.getText().toString();
        Intent intent=new Intent(this,TabellaOrdinazione.class);
        intent.putExtra(TabellaOrdinazione.TIPO,b);
        startActivity(intent);
    }

    private void sendDataAntipasti() {
        a=antipasti.getText().toString();
        tipo=tipotavolo.getText().toString();

        Intent intent=new Intent(this, Prodotto.class);
        intent.putExtra(Prodotto.NOMECATEGORIA,a);
        intent.putExtra(Prodotto.TIPO,tipo);
        startActivity(intent);


    }
}
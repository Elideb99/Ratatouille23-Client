package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.myact.R;

public class Piatti extends AppCompatActivity {

    Button antipasti,primi,secondi,contorni,bevande,dessert,riepilogo;
    String a,b,c,d,e,f;

    TextView tipotavolo;
    public static final String TIPO="TIPO";
    String tipo;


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

        primi=findViewById(R.id.buttonprimiord);
        primi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataPrimi();
            }
        });
        secondi=findViewById(R.id.buttonsecondiord);
        secondi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataSecondi();
            }
        });
        contorni=findViewById(R.id.buttoncontorniord);
        contorni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataContorni();
            }
        });
        bevande=findViewById(R.id.buttonbevandeord);
        bevande.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataBevande();
            }
        });
        dessert=findViewById(R.id.buttondessertord);
        dessert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataDessert();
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

    private void sendDataDessert() {
        f=dessert.getText().toString();
        tipo=tipotavolo.getText().toString();

        Intent intent=new Intent(this, Prodotto.class);
        intent.putExtra(Prodotto.NOMECATEGORIA,f);
        intent.putExtra(Prodotto.TIPO,tipo);
        startActivity(intent);
    }

    private void sendDataBevande() {
        e=bevande.getText().toString();
        tipo=tipotavolo.getText().toString();

        Intent intent=new Intent(this, Prodotto.class);
        intent.putExtra(Prodotto.NOMECATEGORIA,e);
        intent.putExtra(Prodotto.TIPO,tipo);
        startActivity(intent);
    }

    private void sendDataContorni() {
        d=contorni.getText().toString();
        tipo=tipotavolo.getText().toString();

        Intent intent=new Intent(this, Prodotto.class);
        intent.putExtra(Prodotto.NOMECATEGORIA,d);
        intent.putExtra(Prodotto.TIPO,tipo);
        startActivity(intent);
    }

    private void sendDataSecondi() {
        c=secondi.getText().toString();
        tipo=tipotavolo.getText().toString();

        Intent intent=new Intent(this, Prodotto.class);
        intent.putExtra(Prodotto.NOMECATEGORIA,c);
        intent.putExtra(Prodotto.TIPO,tipo);
        startActivity(intent);
    }

    private void sendDataPrimi() {
        b=primi.getText().toString();
        tipo=tipotavolo.getText().toString();


        Intent intent=new Intent(this, Prodotto.class);
        intent.putExtra(Prodotto.NOMECATEGORIA,b);
        intent.putExtra(Prodotto.TIPO,tipo);
        startActivity(intent);

    }

    private void sendTavolo() {
        Intent intent=new Intent(this, TabellaOrdinazione.class);
        intent.putExtra(TabellaOrdinazione.TIPO,tipo);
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
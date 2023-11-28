package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.myact.R;

public class Tavoli extends AppCompatActivity {


    Button tavolo1,tavolo2,tavolo3,tavolo4,tavolo5,tavolo6;
    String t1,t2,t3,t4,t5,t6;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tavoli);

        tavolo1=findViewById(R.id.buttontavolo1);
        tavolo2=findViewById(R.id.buttontavolo2);
        tavolo3=findViewById(R.id.buttontavolo3);
        tavolo4=findViewById(R.id.buttontavolo4);
        tavolo5=findViewById(R.id.buttontavolo5);
        tavolo6=findViewById(R.id.buttontavolo6);

        tavolo1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               sendDataProdotto();
            }
        });

        tavolo2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                sendDataProdotto2();

            }
        });

        tavolo3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                sendDataProdotto3();

            }
        });
        tavolo4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                sendDataProdotto4();

            }
        });
        tavolo5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                sendDataProdotto5();

            }
        });
        tavolo6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                sendDataProdotto6();

            }
        });
    }

    private void sendDataProdotto6() {
        t6=tavolo6.getText().toString();
        Intent intent=new Intent(this, Piatti.class);
        intent.putExtra(Piatti.TIPO,t6);
        startActivity(intent);

    }

    private void sendDataProdotto5() {
        t5=tavolo5.getText().toString();
        Intent intent=new Intent(this,Piatti.class);
        intent.putExtra(Piatti.TIPO,t5);
        startActivity(intent);
    }

    private void sendDataProdotto4() {
        t4=tavolo4.getText().toString();
        Intent intent=new Intent(this,Piatti.class);
        intent.putExtra(Piatti.TIPO,t4);
        startActivity(intent);
    }

    private void sendDataProdotto3() {
        t3=tavolo3.getText().toString();
        Intent intent=new Intent(this,Piatti.class);
        intent.putExtra(Piatti.TIPO,t3);
        startActivity(intent);
    }

    private void sendDataProdotto() {
        t1=tavolo1.getText().toString();
        Intent intent=new Intent(this,Piatti.class);
        intent.putExtra(Piatti.TIPO,t1);
        startActivity(intent);
    }

    private void sendDataProdotto2() {
        t2=tavolo2.getText().toString();
        Intent intent=new Intent(this,Piatti.class);
        intent.putExtra(Piatti.TIPO,t2);
        startActivity(intent);
    }


}
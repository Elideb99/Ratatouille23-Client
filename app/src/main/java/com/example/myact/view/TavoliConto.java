package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.myact.R;

public class TavoliConto extends AppCompatActivity {

    Button tavolo1,tavolo2,tavolo3,tavolo4,tavolo5,tavolo6;
    String t1,t2,t3,t4,t5,t6;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tavoli_conto);
        tavolo1=findViewById(R.id.btntavolo1);
        tavolo1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataTavolo1();
            }
        });

        tavolo2=findViewById(R.id.btntavolo2);
        tavolo2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataTavolo2();

            }
        });
        tavolo3=findViewById(R.id.btntavolo3);
        tavolo3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataTavolo3();
            }
        });
        tavolo4=findViewById(R.id.btntavolo4);
        tavolo4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataTavolo4();
            }
        });
        tavolo5=findViewById(R.id.btntavolo5);
        tavolo5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataTavolo5();
            }
        });
        tavolo6=findViewById(R.id.btntavolo6);
        tavolo6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendDataTavolo6();
            }
        });
    }

    private void sendDataTavolo6() {
        t6=tavolo6.getText().toString();
        Intent intent=new Intent(this, GestioneConto.class);
        intent.putExtra(GestioneConto.TIPO,t6);
        startActivity(intent);
    }

    private void sendDataTavolo5() {
        t5=tavolo5.getText().toString();
        Intent intent=new Intent(this,GestioneConto.class);
        intent.putExtra(GestioneConto.TIPO,t5);
        startActivity(intent);

    }

    private void sendDataTavolo4() {
        t4=tavolo4.getText().toString();
        Intent intent=new Intent(this,GestioneConto.class);
        intent.putExtra(GestioneConto.TIPO,t4);
        startActivity(intent);
    }

    private void sendDataTavolo3() {
        t3=tavolo3.getText().toString();
        Intent intent=new Intent(this,GestioneConto.class);
        intent.putExtra(GestioneConto.TIPO,t3);
        startActivity(intent);
    }

    private void sendDataTavolo2() {
        t2=tavolo2.getText().toString();
        Intent intent=new Intent(this,GestioneConto.class);
        intent.putExtra(GestioneConto.TIPO,t2);
        startActivity(intent);

    }

    private void sendDataTavolo1() {
        t1=tavolo1.getText().toString();
        Intent intent=new Intent(this,GestioneConto.class);
        intent.putExtra(GestioneConto.TIPO,t1);
        startActivity(intent);
    }
}
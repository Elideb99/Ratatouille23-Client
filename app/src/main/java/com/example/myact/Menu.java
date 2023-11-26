package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class Menu extends AppCompatActivity {
   private Button buttonantipasti;
   private Button buttonprimi,buttonsecondi,buttoncontorni,buttondessert,buttonbevande;
    private String button,buttonp,buttons,buttonc,buttond,buttonbev;
    private FloatingActionButton menu;




    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        buttonbevande=findViewById(R.id.buttonbevande);
        buttonbevande.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataBevande();
            }
        });

        buttondessert=findViewById(R.id.buttondessert);
        buttondessert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataDessert();
            }
        });


        buttonprimi=findViewById(R.id.buttonprimi);
        buttonprimi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataPrimi();
            }
        });
        buttonsecondi=findViewById(R.id.buttonsecondi);
        buttonsecondi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataSecondi();
            }
        });

        buttoncontorni=findViewById(R.id.buttoncontorni);
        buttoncontorni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataContorni();
            }
        });



        buttonantipasti=findViewById(R.id.buttonantipasti);
        buttonantipasti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendData();

            }
        });
        
        menu=findViewById(R.id.aprimenu);
        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               // openDialog();
                openAggiungiMenu();
            }
        });
    }

    private void openAggiungiMenu() {
        Intent intent=new Intent(this, AggiungiMenu.class);
        startActivity(intent);
    }

    private void openDialog() {
    ExampleDialog exampleDialog=new ExampleDialog();
    exampleDialog.show(getSupportFragmentManager(),"example dialog");

    }

    private void sendDataBevande() {
        buttonbev=buttonbevande.getText().toString();

        Intent intent=new Intent(this, TabellaElementi.class);
        intent.putExtra(TabellaElementi.NOMECATEGORIA,buttonbev);
        startActivity(intent);
    }

    private void sendDataDessert() {

        buttond=buttondessert.getText().toString();

        Intent intent=new Intent(this, TabellaElementi.class);
        intent.putExtra(TabellaElementi.NOMECATEGORIA,buttond);
        startActivity(intent);
    }

    private void sendDataContorni() {

        buttonc=buttoncontorni.getText().toString();

        Intent intent=new Intent(this, TabellaElementi.class);
        intent.putExtra(TabellaElementi.NOMECATEGORIA,buttonc);
        startActivity(intent);
    }

    private void sendDataSecondi() {
        buttons=buttonsecondi.getText().toString();

        Intent intent=new Intent(this, TabellaElementi.class);
        intent.putExtra(TabellaElementi.NOMECATEGORIA,buttons);
        startActivity(intent);
    }

    private void sendDataPrimi() {
        buttonp=buttonprimi.getText().toString();

        Intent intent=new Intent(this, TabellaElementi.class);
        intent.putExtra(TabellaElementi.NOMECATEGORIA,buttonp);
        startActivity(intent);
    }


    public void openAntipasti()
    {
        Intent intent=new Intent(this, TabellaElementi.class);
        startActivity(intent);
    }

    public void sendData()
    {
        button=buttonantipasti.getText().toString();

        Intent intent=new Intent(this, TabellaElementi.class);
        intent.putExtra(TabellaElementi.NOMECATEGORIA,button);
        startActivity(intent);

    }
}
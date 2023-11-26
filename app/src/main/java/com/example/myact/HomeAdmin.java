package com.example.myact;

import static com.example.myact.R.*;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.example.myact.model.Amministratore;
import com.example.myact.model.Dipendente;
import com.example.myact.retrofit.AdminAPI;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.DipendenteAPI;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeAdmin extends AppCompatActivity {

   private ImageView imagedipendenti;
   Button exit;
   private ImageView buttonact,buttonstatistiche;







    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(layout.activity_home_admin);

        imagedipendenti=findViewById(id.imagedipendenti);
        imagedipendenti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openTabellaDip();

            }
        });
        exit=findViewById(id.exit);
        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                showStartDialog();

            }
        });

        buttonact=findViewById(id.buttonattivita);
        buttonact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openAttivita();
            }
        });

        buttonstatistiche=findViewById(id.statistiche);
        buttonstatistiche.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openStatistiche();
            }
        });



    }

    private void openStatistiche() {
        Intent intent=new Intent(this,Statistiche.class);
        startActivity(intent);
    }

    private void openAttivita() {
        Intent intent=new Intent(this,TabellaAttivita.class);
        startActivity(intent);
    }

    public void openTabellaDip()
    {
        Intent intent=new Intent(this,Tabelladipendenti.class);
        startActivity(intent);
    }

   public void openGestioneDip()
    {
        Intent intent=new Intent(this, GestioneDipendenti.class);
        startActivity(intent);

    }

    private void showStartDialog() {

        new AlertDialog.Builder(this)
                .setTitle("Exit!")
                .setMessage("Sei sicuro di voler effettuare il log-out?")
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        openLoginAdmin();




                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .create().show();
    }

    public void openLoginAdmin()
    {
        Intent intent=new Intent(this, LoginAdmin.class);
        startActivity(intent);

    }





}
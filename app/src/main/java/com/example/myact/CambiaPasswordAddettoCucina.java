package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.myact.model.Dipendente;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.DipendenteAPI;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CambiaPasswordAddettoCucina extends AppCompatActivity {

    private Button confermabutton,annullabutton;
    private EditText email,password;
    AlertDialog.Builder builder;
    boolean validation=checkValidation();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambia_password_addetto_cucina);

        email=findViewById(R.id.inseriscilatuaemailcucina);
        password=findViewById(R.id.nuovapasscucina);
        builder=new AlertDialog.Builder(this);
        confermabutton= findViewById(R.id.buttonconfermacucina);

        annullabutton=findViewById(R.id.buttonannullacucina);
        annullabutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openLoginAddettoAllaCucina();
            }
        });
        confermabutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (validation) {
                    builder.setTitle("Attenzione!!")
                            .setMessage("Sicuro di voler confermare?")
                            .setCancelable(true)
                            .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    cambiaPasswordAddettoCucina();
                                    openLoginAddettoAllaCucina();
                                }
                            })
                            .setNegativeButton("No", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    openCambiaPasswordAddettoCucina();
                                }
                            }).show();
                }
            }
        });

    }
    private boolean checkValidation() {
        boolean validation=true;
        if(email.getText().toString().trim().length()<1 || password.getText().toString().trim().length()<1)
        {
            Toast.makeText(CambiaPasswordAddettoCucina.this,"Uno dei campi può essere vuoto!",Toast.LENGTH_LONG).show();
            validation=false;

        }
        return validation;

    }

    private void openCambiaPasswordAddettoCucina() {
        Intent intent=new Intent(this,CambiaPasswordAddettoCucina.class);
        startActivity(intent);
    }

    private void openLoginAddettoAllaCucina() {
        Intent intent=new Intent(this,LoginAddettoCucina.class);
        startActivity(intent);
    }

    private void cambiaPasswordAddettoCucina() {
        Dipendente dipendente=new Dipendente();
        String emailcucina=String.valueOf(email.getText());
        String pass=String.valueOf(password.getText());

        dipendente.setEmailDipendente(emailcucina);
        dipendente.setPasswordDipendente(pass);

        DipendenteAPI dipendenteApi= BaseEndPoint.retrofit.create(DipendenteAPI.class);
        dipendenteApi.updateDipendente(dipendente);
        Call<Dipendente> update=dipendenteApi.updateDipendente(dipendente);
        update.enqueue(new Callback<Dipendente>() {
            @Override
            public void onResponse(Call<Dipendente> call, Response<Dipendente> response) {
                try{
                    if(response.isSuccessful()){
                        Toast.makeText(CambiaPasswordAddettoCucina.this, "Update effettuato!", Toast.LENGTH_SHORT).show();
                        openLoginAddettoAllaCucina();
                    }else{
                        Toast.makeText(CambiaPasswordAddettoCucina.this, "Update fallito!", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    Toast.makeText(CambiaPasswordAddettoCucina.this, "Errore!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Dipendente> call, Throwable t) {
                Toast.makeText(CambiaPasswordAddettoCucina.this, "Errore!", Toast.LENGTH_SHORT).show();
            }
        });


    }
}
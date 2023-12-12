package com.example.myact.view;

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

import com.example.myact.R;
import com.example.myact.model.Dipendente;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.DipendenteAPI;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CambiaPasswordAddettoSala extends AppCompatActivity {


    private Button conferma,annulla;
    AlertDialog.Builder builder;
    private EditText emailDip,nuovapass;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambia_password_addetto_sala);

        emailDip=findViewById(R.id.inseriscilatuaemailsala);
        nuovapass=findViewById(R.id.nuovapasssala);
        conferma=findViewById(R.id.buttonconfermasala);
        builder=new AlertDialog.Builder(this);

        annulla=findViewById(R.id.buttonannullasala);
        annulla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openLoginAddettoSala();
            }
        });
        conferma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validation=checkValidation();
                if (validation) {


                    builder.setTitle("Attenzione!!")
                            .setMessage("Sei sicuro di voler confermare?")
                            .setCancelable(true)
                            .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    cambiaPasswordAddettoSala();
                                    openLoginAddettoSala();
                                }
                            })
                            .setNegativeButton("No", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    openCambiaPasswordAddettoSala();
                                }
                            })
                            .show();

                }
            }
        });
    }

    private boolean checkValidation() {
        boolean validation=true;
        if(emailDip.getText().toString().trim().length()<1 || (nuovapass.getText().toString().trim().length()<1 || nuovapass.getText().toString().equals("1234")) )
        {
            Toast.makeText(CambiaPasswordAddettoSala.this,"Errore!",Toast.LENGTH_LONG).show();
            validation=false;

        }
        return validation;

    }


    private void openCambiaPasswordAddettoSala() {
        Intent intent=new Intent(this, CambiaPasswordAddettoSala.class);
        startActivity(intent);
    }

    public void openLoginAddettoSala(){
        Intent intent=new Intent(this,LoginAddettoSala.class);
        startActivity(intent);
    }



    void cambiaPasswordAddettoSala(){
        Dipendente dipendente=new Dipendente();
        String email=String.valueOf(emailDip.getText());
        String password=String.valueOf(nuovapass.getText());

        dipendente.setEmailDipendente(email);
        dipendente.setPasswordDipendente(password);


        DipendenteAPI dipendenteApi= BaseEndPoint.retrofit.create(DipendenteAPI.class);
        dipendenteApi.updateDipendente(dipendente);
        Call<Dipendente> update=dipendenteApi.updateDipendente(dipendente);
        update.enqueue(new Callback<Dipendente>() {
            @Override
            public void onResponse(Call<Dipendente> call, Response<Dipendente> response) {
                try {

                    if (response.isSuccessful()) {
                        Toast.makeText(CambiaPasswordAddettoSala.this, "Update effettuato!", Toast.LENGTH_SHORT).show();
                        openLoginAddettoSala();

                    } else {
                        Toast.makeText(CambiaPasswordAddettoSala.this, "Update fallito.", Toast.LENGTH_SHORT).show();

                    }

                } catch (Exception e) {
                    Toast.makeText(CambiaPasswordAddettoSala.this, "Errore.", Toast.LENGTH_SHORT).show();
                }
            }


            @Override
            public void onFailure(Call<Dipendente> call, Throwable t) {
                Toast.makeText(CambiaPasswordAddettoSala.this,"Errore.",Toast.LENGTH_SHORT).show();
            }
        });
    }
}

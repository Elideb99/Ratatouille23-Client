package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.model.Dipendente;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.DipendenteAPI;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CambiaPasswordSupervisore extends AppCompatActivity {

    Button confermapasswordsup;
    TextView inseriscilatuaemail,inseriscinuovapass;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambia_password_dipendente);

        confermapasswordsup=findViewById(R.id.buttonconfermasup);
        inseriscilatuaemail=findViewById(R.id.inseriscilatuaemailsup);
        inseriscinuovapass=findViewById(R.id.nuovapasssup);

        confermapasswordsup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validation = checkValidation();
                if (validation) {
                    Dipendente dipendente = new Dipendente();

                    String email = String.valueOf(inseriscilatuaemail.getText());
                    String password = String.valueOf(inseriscinuovapass.getText());

                    dipendente.setEmailDipendente(email);
                    dipendente.setPasswordDipendente(password);


                    DipendenteAPI dipendenteAPI = BaseEndPoint.retrofit.create(DipendenteAPI.class);
                    dipendenteAPI.updateDipendente(dipendente);
                    Call<Dipendente> update = dipendenteAPI.updateDipendente(dipendente);

                    update.enqueue(new Callback<Dipendente>() {
                        @Override
                        public void onResponse(Call<Dipendente> call, Response<Dipendente> response) {
                            try {
                                if (response.isSuccessful()) {
                                    Toast.makeText(CambiaPasswordSupervisore.this, "Update effettuato!", Toast.LENGTH_SHORT).show();
                                    openLoginSup();
                                } else {
                                    Toast.makeText(CambiaPasswordSupervisore.this, "Update fallito.", Toast.LENGTH_SHORT).show();

                                }
                            } catch (Exception e) {
                                Toast.makeText(CambiaPasswordSupervisore.this, "Errore.", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Dipendente> call, Throwable t) {
                            Toast.makeText(CambiaPasswordSupervisore.this, "Errore.", Toast.LENGTH_SHORT).show();
                        }
                    });

                }
            }
        });

    }

    private boolean checkValidation() {

        boolean validation=true;

        if(inseriscilatuaemail.getText().toString().trim().length()<1 ||(inseriscinuovapass.getText().toString().trim().length()<1 || inseriscinuovapass.getText().toString().equals("1234")))
        {
            Toast.makeText(CambiaPasswordSupervisore.this,"Errore!",Toast.LENGTH_LONG).show();
            validation=false;
        }
        return validation;

    }

    //cambiare
    private void openLoginSup() {

        Intent intent = new Intent(this, LoginSupervisore.class);
        startActivity(intent);
    }
}
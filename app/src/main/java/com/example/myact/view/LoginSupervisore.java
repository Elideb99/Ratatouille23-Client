package com.example.myact.view;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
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

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginSupervisore extends AppCompatActivity {

     private Button loginsupervisore;
     private TextView emailsup,passwordsup,passworddimenticatasup;
     TextView supervisore;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_supervisore);

        Dipendente dipendente=new Dipendente();

        supervisore=findViewById(R.id.txtsupervisore);
        emailsup=findViewById(R.id.emailSup);
        passwordsup=findViewById(R.id.passwordSup);
        passworddimenticatasup=findViewById(R.id.passworddimenticatasup);
        loginsupervisore=findViewById(R.id.buttonloginSup);

        loginsupervisore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                boolean validation= checkValidation();
                if(validation) {

                    String sup=supervisore.getText().toString();

                    dipendente.setEmailDipendente(emailsup.getText().toString().trim());
                    dipendente.setPasswordDipendente(passwordsup.getText().toString().trim());

                    DipendenteAPI dipendenteApi= BaseEndPoint.retrofit.create(DipendenteAPI.class);
                    dipendenteApi.checkEmailAndPassword(dipendente,sup);

                    Call<Map> checkMapCall=dipendenteApi.checkEmailAndPassword(dipendente,sup);
                    checkMapCall.enqueue(new Callback<Map>() {
                        @Override
                        public void onResponse(Call<Map> call, Response<Map> response) {
                            if(response.isSuccessful()) {

                                if(passwordsup.getText().toString().equals("1234"))
                                {
                                    showStartDialog();
                                }
                                else
                                {
                                    Toast.makeText(LoginSupervisore.this, "Login effettuato!", Toast.LENGTH_SHORT).show();
                                    openHomeSup();

                                }

                            }else
                            {
                                Toast.makeText(LoginSupervisore.this, "Riprova.", Toast.LENGTH_SHORT).show();

                            }
                        }

                        @Override
                        public void onFailure(Call<Map> call, Throwable t) {
                            Toast.makeText(LoginSupervisore.this, "Login fallito.", Toast.LENGTH_SHORT).show();
                            Logger.getLogger(LoginSupervisore.class.getName()).log(Level.SEVERE, "Errore!", t);
                        }
                    });





                }

                passworddimenticatasup.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        openCambiaPasswordSup();
                    }
                });


            }
        });
    }

    private void showStartDialog() {

        new AlertDialog.Builder(this)
                .setTitle("Attenzione!!")
                .setMessage("Login effettuato! E' necessario che venga cambiata la password al primo accesso.")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        openCambiaPasswordSup();
                    }
                })
                .create().show();
    }

    private void openCambiaPasswordSup() {
        Intent intent=new Intent(this, CambiaPasswordSupervisore.class);
        startActivity(intent);
    }


    private void openHomeSup() {

        Intent intent=new Intent(this,HomeSupervisore.class);
        startActivity(intent);

    }


    private boolean checkValidation()
    {
        boolean validation=true;
        if(emailsup.getText().toString().trim().length()<1)
        {
            emailsup.setError("Inserisci lo username.");
            validation=false;
        }

        if(passwordsup.getText().toString().trim().length()<1)
        {
            passwordsup.setError("Inserisci la password.");
            validation=false;
        }
        return validation;
    }
}
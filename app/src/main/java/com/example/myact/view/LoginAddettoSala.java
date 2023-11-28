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

public class LoginAddettoSala extends AppCompatActivity {

    private EditText email,password;
    private TextView addettoallasala;
    private Button loginAddettoSala;
    private TextView passdimenticatasala;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_addettosala);

        Dipendente dipendente=new Dipendente();
        addettoallasala=findViewById(R.id.txtadettoallasala);

        email=findViewById(R.id.emailAddettoSala);
        password=findViewById(R.id.passwordAddettoSala);
        loginAddettoSala=findViewById(R.id.buttonloginAddettoSala);
        passdimenticatasala=findViewById(R.id.passworddimenticatasala);

        passdimenticatasala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openCambiaPasswordAddettoSala();
            }
        });


        loginAddettoSala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                boolean validation=checkValidation();
                if(validation) {
                    String sala = addettoallasala.getText().toString();


                    dipendente.setEmailDipendente(email.getText().toString().trim());
                    dipendente.setPasswordDipendente(password.getText().toString().trim());

                    DipendenteAPI dipendenteAPI = BaseEndPoint.retrofit.create(DipendenteAPI.class);
                    dipendenteAPI.checkEmailAndPassword(dipendente, sala);

                    Call<Map> checkMap = dipendenteAPI.checkEmailAndPassword(dipendente, sala);

                    checkMap.enqueue(new Callback<Map>() {
                        @Override
                        public void onResponse(Call<Map> call, Response<Map> response) {
                            if (response.isSuccessful()) {

                                if (password.getText().toString().equals("1234")) {
                                    showStartDialog();

                                } else {
                                    Toast.makeText(LoginAddettoSala.this, "Login effettuato!", Toast.LENGTH_SHORT).show();
                                    openHomeAddettoSala();

                                }

                            } else {
                                Toast.makeText(LoginAddettoSala.this, "Riprova.", Toast.LENGTH_SHORT).show();

                            }

                        }

                        @Override
                        public void onFailure(Call<Map> call, Throwable t) {
                            Toast.makeText(LoginAddettoSala.this, "Login fallito.", Toast.LENGTH_SHORT).show();
                            Logger.getLogger(LoginAdmin.class.getName()).log(Level.SEVERE, "Errore!", t);
                        }
                    });
                }



            }
        });




    }

    private boolean checkValidation() {

        boolean validation=true;
        if(email.getText().toString().trim().length()<1)
        {
            email.setError("Inserisci l'email.");
            validation=false;
        }
        if(password.getText().toString().trim().length()<1)
        {
            password.setError("Inserisci password.");
        }
        return validation;

    }


    private void openHomeAddettoSala() {
        Intent intent=new Intent(this,HomeAddettoSala.class);
        startActivity(intent);


    }

    private void showStartDialog() {

        new AlertDialog.Builder(this)
                .setTitle("Attenzione!!")
                .setMessage("Login effettuato! E' necessario che venga cambiata la password al primo accesso.")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        openCambiaPasswordAddettoSala();
                    }
                })
                .create().show();
    }

    void openCambiaPasswordAddettoSala()
    {
        Intent intent=new Intent(this, CambiaPasswordAddettoSala.class);
        startActivity(intent);


    }
}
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

public class LoginAddettoCucina extends AppCompatActivity {

    private EditText email,password;
    private Button loginAdettoCucina;
    private TextView passdimenticatacucina;
    private TextView addettoallacucina;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_addetto_cucina);
        Dipendente dipendente=new Dipendente();
        addettoallacucina=findViewById(R.id.txtaddettocucina);
        email=findViewById(R.id.emailAddettoCucina);
        password=findViewById(R.id.passwordAddettoCucina);
        passdimenticatacucina=findViewById(R.id.passworddimenticatacucina);
        passdimenticatacucina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openCambiaPasswordAddettoCucina();
            }
        });

        loginAdettoCucina=findViewById(R.id.buttonloginAddettoCucina);
        loginAdettoCucina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validation=checkValidation();
                if(validation) {
                    String sala = addettoallacucina.getText().toString();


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
                                    Toast.makeText(LoginAddettoCucina.this, "Login effettuato!", Toast.LENGTH_SHORT).show();
                                    openAvvisi();

                                }

                            } else {
                                Toast.makeText(LoginAddettoCucina.this, "Riprova.", Toast.LENGTH_SHORT).show();

                            }

                        }

                        @Override
                        public void onFailure(Call<Map> call, Throwable t) {
                            Toast.makeText(LoginAddettoCucina.this, "Login fallito.", Toast.LENGTH_SHORT).show();
                            Logger.getLogger(LoginAdmin.class.getName()).log(Level.SEVERE, "Errore!", t);
                        }
                    });
                }

            }
        });
    }

    private void openAvvisi() {
        Intent intent=new Intent(this, TabellaAvvisiDipendente.class);
        startActivity(intent);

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

    private void showStartDialog() {

        new AlertDialog.Builder(this)
                .setTitle("Attenzione!!")
                .setMessage("Login effettuato! E' necessario che venga cambiata la password al primo accesso.")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        openCambiaPasswordAddettoCucina();
                    }
                })
                .create().show();
    }

    private void openCambiaPasswordAddettoCucina() {

        Intent intent=new Intent(this, CambiaPasswordSupervisore.class);
        startActivity(intent);
    }
}
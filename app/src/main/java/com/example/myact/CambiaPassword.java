package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import com.example.myact.model.Amministratore;
import com.example.myact.retrofit.AdminAPI;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.DipendenteAPI;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CambiaPassword extends AppCompatActivity {

    private ImageButton indietrocambiapass;
    private Button buttonconferma;
    private EditText nuovapass, confermapass, emailAdmin;
    boolean validation = checkValidation();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambia_password);

        indietrocambiapass = (ImageButton) findViewById(R.id.buttonindietroCambiaPass);
        indietrocambiapass.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {

                openLoginAdmin();
            }
        });

        emailAdmin=findViewById(R.id.inseriscilatuaemail);
        nuovapass=findViewById(R.id.nuovapass);
        confermapass=findViewById(R.id.confermapass);
        buttonconferma=findViewById(R.id.buttonconferma);

        buttonconferma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (validation) {
                    Amministratore amministratore = new Amministratore();

                    String email = String.valueOf(emailAdmin.getText());
                    String password = String.valueOf(nuovapass.getText());
                    String confermapassword = String.valueOf(confermapass.getText());

                    amministratore.setEmailAdmin(email);
                    amministratore.setPasswordAdmin(password);
                    amministratore.setConfermapasswordAdmin(confermapassword);


                    AdminAPI adminAPI = BaseEndPoint.retrofit.create(AdminAPI.class);
                    adminAPI.modificaAmministratore(amministratore);
                    Call<Amministratore> update = adminAPI.modificaAmministratore(amministratore);

                    update.enqueue(new Callback<Amministratore>() {
                        @Override
                        public void onResponse(Call<Amministratore> call, Response<Amministratore> response) {
                            try {
                                if (response.isSuccessful()) {
                                    Toast.makeText(CambiaPassword.this, "Update effettuato!", Toast.LENGTH_SHORT).show();
                                    openLoginAdmin();
                                } else {
                                    Toast.makeText(CambiaPassword.this, "Update fallito.", Toast.LENGTH_SHORT).show();

                                }
                            } catch (Exception e) {
                                Toast.makeText(CambiaPassword.this, "Errore.", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Amministratore> call, Throwable t) {
                            Toast.makeText(CambiaPassword.this, "Errore.", Toast.LENGTH_SHORT).show();
                        }
                    });

                }
            }
        });




    }

    private boolean checkValidation() {
        boolean validation=true;

        if(emailAdmin.getText().toString().trim().length()<1 || nuovapass.getText().toString().trim().length()<1 ||
                confermapass.getText().toString().trim().length()<1)
        {
            Toast.makeText(CambiaPassword.this,"Uno dei campi può essere vuoto!",Toast.LENGTH_LONG).show();
            validation=false;
        }

        if(!nuovapass.getText().equals(confermapass))
        {
            Toast.makeText(CambiaPassword.this,"Password e conferma password non coincidono!",Toast.LENGTH_LONG).show();
            validation=false;

        }
        return validation;

    }

    void openLoginAdmin() {
        Intent intent = new Intent(this, LoginAdmin.class);
        startActivity(intent);

    }
}

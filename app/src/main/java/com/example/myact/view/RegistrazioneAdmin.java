package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.model.Amministratore;
import com.example.myact.presenter.retrofit.AdminAPI;
import com.example.myact.presenter.retrofit.BaseEndPoint;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistrazioneAdmin extends AppCompatActivity {


    EditText nomeAdmin, cognomeAdmin, emailAdmin, telefonoAdmin, usernameAdmin, passwordAdmin, confermapasswordAdmin;
    Button buttonRegistrati;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrazione_admin);

        nomeAdmin = findViewById(R.id.nomeAdmin);
        cognomeAdmin = findViewById(R.id.cognomeAdmin);
        emailAdmin = findViewById(R.id.emailAdmin);
        telefonoAdmin = findViewById(R.id.cellulareAdmin);
        usernameAdmin = findViewById(R.id.usernameAdmin);
        passwordAdmin = findViewById(R.id.passwordAdmin);
        confermapasswordAdmin = findViewById(R.id.confermapasswordAdmin);


        buttonRegistrati = findViewById(R.id.buttonregistrati);
        buttonRegistrati.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validation = checkValidation();

                if (validation) {
                    String nome = String.valueOf(nomeAdmin.getText());
                    String cognome = String.valueOf(cognomeAdmin.getText());
                    String email = String.valueOf(emailAdmin.getText());
                    String cellulare = String.valueOf(telefonoAdmin.getText());
                    String username = String.valueOf(usernameAdmin.getText());
                    String password = String.valueOf(passwordAdmin.getText());
                    String confermapassword = String.valueOf(confermapasswordAdmin.getText());

                    Amministratore admin = new Amministratore();
                    admin.setNomeAdmin(nome);
                    admin.setCognomeAdmin(cognome);
                    admin.setEmailAdmin(email);
                    admin.setTelefonoAdmin(cellulare);
                    admin.setUsernameAdmin(username);
                    admin.setPasswordAdmin(password);
                    admin.setConfermapasswordAdmin(confermapassword);

                    AdminAPI adminAPI = BaseEndPoint.retrofit.create(AdminAPI.class);
                    adminAPI.aggiungiAmministratore(admin);
                    Call<Map> putDataCall = adminAPI.aggiungiAmministratore(admin);


                    putDataCall.enqueue(new Callback<Map>() {
                        @Override
                        public void onResponse(Call<Map> call, Response<Map> response) {
                            Toast.makeText(RegistrazioneAdmin.this, "Registrazione effettuata!", Toast.LENGTH_SHORT).show();
                            openLoginAdmin();
                        }

                        @Override
                        public void onFailure(Call<Map> call, Throwable t) {

                            Toast.makeText(RegistrazioneAdmin.this, "Registrazione fallita.", Toast.LENGTH_SHORT).show();
                            Logger.getLogger(RegistrazioneAdmin.class.getName()).log(Level.SEVERE, "Errore!", t);
                        }
                    });

                }
            }
        });


    }

    private boolean checkValidation() {

        boolean validation=true;
        if(nomeAdmin.getText().toString().trim().length()<1 || cognomeAdmin.getText().toString().trim().length()<1 || telefonoAdmin.getText().toString().length()!=10 ||
                (emailAdmin.getText().toString().length()>1 && !isValidEmail(emailAdmin.getText().toString())) || usernameAdmin.getText().toString().trim().length()<1
                || passwordAdmin.getText().toString().trim().length()<1 || confermapasswordAdmin.getText().toString().trim().length()<1 ||
                        !passwordAdmin.getText().toString().equals(confermapasswordAdmin.getText().toString()))
        {
            Toast.makeText(RegistrazioneAdmin.this,"Errore!",Toast.LENGTH_LONG).show();
            validation=false;
        }

        return validation;
    }

    public boolean isValidEmail(String email)
    {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public void openLoginAdmin()
    {
        Intent intent=new Intent(this, LoginAdmin.class);
        startActivity(intent);


    }





}
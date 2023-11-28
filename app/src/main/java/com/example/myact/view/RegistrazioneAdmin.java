package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.helper.StringHelper;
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


    EditText nomeAdmin,cognomeAdmin,emailAdmin,telefonoAdmin,usernameAdmin,passwordAdmin,confermapasswordAdmin;
    Button buttonRegistrati;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrazione_admin);

        nomeAdmin= findViewById(R.id.nomeAdmin);
        cognomeAdmin=findViewById(R.id.cognomeAdmin);
        emailAdmin=findViewById(R.id.emailAdmin);
        telefonoAdmin=findViewById(R.id.cellulareAdmin);
        usernameAdmin=findViewById(R.id.usernameAdmin);
        passwordAdmin=findViewById(R.id.passwordAdmin);
        confermapasswordAdmin=findViewById(R.id.confermapasswordAdmin);

        buttonRegistrati=findViewById(R.id.buttonregistrati);
        buttonRegistrati.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                validateFields();
                inizializeComponents();
            }
        });


    }

    public boolean validateNomeAdmin()
    {
        String nome=nomeAdmin.getText().toString();
        if(nome.isEmpty())
        {
            nomeAdmin.setError("Il nome non può essere vuoto.");
            return false;
        }else
        {
            nomeAdmin.setError(null);
            return true;
        }

    }

    public boolean validateCelAdmin()
    {
        String cel=telefonoAdmin.getText().toString();
        if(cel.isEmpty())
        {
            telefonoAdmin.setError("Il telefono non può essere vuoto.");
            return false;
        }else
        {
            telefonoAdmin.setError(null);
            return true;
        }

    }

    public boolean validateCognomeAdmin()
    {
        String cognome=cognomeAdmin.getText().toString();
        if(cognome.isEmpty())
        {
            cognomeAdmin.setError("Il cognome non può essere vuoto.");
            return false;
        }else
        {
            cognomeAdmin.setError(null);
            return true;
        }

    }

    public boolean validateUsernameCAdmin()
    {
        String username=usernameAdmin.getText().toString();
        if(username.isEmpty())
        {
            usernameAdmin.setError("Il cognome non può essere vuoto.");
            return false;
        }else
        {
            usernameAdmin.setError(null);
            return true;
        }

    }

    public boolean validatePasswordAdminandConfermaPassword()
    {
        String password=passwordAdmin.getText().toString();
        String confermap= confermapasswordAdmin.getText().toString();

        if(password.isEmpty() || confermap.isEmpty())
        {
            passwordAdmin.setError("La password non può essere vuota.");
            confermapasswordAdmin.setError("Conferma password non può essere vuota.");
            return false;

        }else
        {
            passwordAdmin.setError(null);
            confermapasswordAdmin.setError(null);
            return true;
        }
    }



    public boolean validateEmailAdmin()
    {
        String email=emailAdmin.getText().toString();
        if(email.isEmpty())
        {
            emailAdmin.setError("Il compo email non può essere vuoto.");
            return false;

        }else if(!StringHelper.regexEmailValidationPattern(email))
        {
            emailAdmin.setError("Digita un'email valida.");
            return false;

        }else
        {
            emailAdmin.setError(null);
            return true;
        }

    }

    public void validateFields() {
        if (validateNomeAdmin() || validateCognomeAdmin() || validateEmailAdmin() || validateCelAdmin() || validateUsernameCAdmin() || validatePasswordAdminandConfermaPassword())
        {
            return;
        }
        Toast.makeText(RegistrazioneAdmin.this,"Registrazione effettuata!",Toast.LENGTH_LONG).show();

    }







    private void inizializeComponents()
    {
        EditText inputEditNome=findViewById(R.id.nomeAdmin);
        EditText inputEditCognome=findViewById(R.id.cognomeAdmin);
        EditText inputEditEmail=findViewById(R.id.emailAdmin);
        EditText inputEditCellulare=findViewById(R.id.cellulareAdmin);
        EditText inputEditUsername=findViewById(R.id.usernameAdmin);
        EditText inputEditPassword=findViewById(R.id.passwordAdmin);
        EditText inputEditConfermaPass=findViewById(R.id.confermapasswordAdmin);
        Button buttonRegistrati=findViewById(R.id.buttonregistrati);

        buttonRegistrati.setOnClickListener(view ->
        {

            String nome=String.valueOf(inputEditNome.getText());
            String cognome=String.valueOf(inputEditCognome.getText());
            String email=String.valueOf(inputEditEmail.getText());
            String cellulare=String.valueOf(inputEditCellulare.getText());
            String username=String.valueOf(inputEditUsername.getText());
            String password=String.valueOf(inputEditPassword.getText());
            String confermapassword=String.valueOf(inputEditConfermaPass.getText());

            Amministratore admin=new Amministratore();
            admin.setNomeAdmin(nome);
            admin.setCognomeAdmin(cognome);
            admin.setEmailAdmin(email);
            admin.setTelefonoAdmin(cellulare);
            admin.setUsernameAdmin(username);
            admin.setPasswordAdmin(password);
            admin.setConfermapasswordAdmin(confermapassword);

            AdminAPI adminAPI= BaseEndPoint.retrofit.create(AdminAPI.class);
            adminAPI.aggiungiAmministratore(admin);
            Call<Map> putDataCall= adminAPI.aggiungiAmministratore(admin);


            putDataCall.enqueue(new Callback<Map>() {
                @Override
                public void onResponse(Call<Map> call, Response<Map> response) {
                    Toast.makeText(RegistrazioneAdmin.this,"Registrazione effettuata!",Toast.LENGTH_SHORT).show();
                    openLoginAdmin();
                }

                @Override
                public void onFailure(Call<Map> call, Throwable t) {

                    Toast.makeText(RegistrazioneAdmin.this,"Registrazione fallita.",Toast.LENGTH_SHORT).show();

                    Logger.getLogger(RegistrazioneAdmin.class.getName()).log(Level.SEVERE,"Errore!",t);
                }
            });

        });
    }

    public void openLoginAdmin()
    {
        Intent intent=new Intent(this, LoginAdmin.class);
        startActivity(intent);


    }





}
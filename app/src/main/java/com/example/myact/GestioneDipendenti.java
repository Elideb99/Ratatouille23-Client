package com.example.myact;

import static com.example.myact.R.*;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myact.adapter.DipendenteAdapter;
import com.example.myact.model.Dipendente;
import com.example.myact.retrofit.AdminAPI;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.DipendenteAPI;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GestioneDipendenti extends AppCompatActivity {


    EditText nomeDip,cognomeDip,emailDip,cellulareDip;
    Spinner spinnerAttività, spinnerIncarico;
    Button buttoninserisci;

    boolean validation=checkValidation();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(layout.activity_gestione_dipendenti);

        nomeDip=findViewById(id.nomeDip);
        cognomeDip=findViewById(id.cognomeDip);
        emailDip=findViewById(id.emailDip);
        cellulareDip=findViewById(id.cellulareDip);
        spinnerAttività=findViewById(id.spinnerAttività);
        spinnerIncarico=findViewById(id.spinnerIncarico);

        buttoninserisci = findViewById(id.buttoninserisci);

        buttoninserisci.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                inizializeComponents();
            }
        });

    }

    private void inizializeComponents() {

        if (validation) {


            EditText nomeDip = findViewById(id.nomeDip);
            EditText cognomeDip = findViewById(id.cognomeDip);
            EditText cellulareDip = findViewById(id.cellulareDip);
            EditText emailDip = findViewById(id.emailDip);
            Button inserisci = findViewById(id.buttoninserisci);
            Dipendente dipendente = new Dipendente();
            inserisci.setOnClickListener(view -> {

                String nome = String.valueOf(nomeDip.getText());
                String cognome = String.valueOf(cognomeDip.getText());
                String cellulare = String.valueOf(cellulareDip.getText());
                String email = String.valueOf(emailDip.getText());
                String attività = String.valueOf(spinnerAttività.getSelectedItem());
                String incarico = String.valueOf(spinnerIncarico.getSelectedItem());

                dipendente.setNomeDipendente(nome);
                dipendente.setCognomeDipendente(cognome);
                dipendente.setTelefonoDipendente(cellulare);
                dipendente.setEmailDipendente(email);
                dipendente.setIncaricoDipendente(incarico);
                dipendente.setAttivitàDipendente(attività);


                DipendenteAPI dipendenteAPI = BaseEndPoint.retrofit.create(DipendenteAPI.class);
                dipendenteAPI.inserisciDipendente(dipendente);

                Call<Dipendente> putData = dipendenteAPI.inserisciDipendente(dipendente);

                putData.enqueue(new Callback<Dipendente>() {
                    @Override
                    public void onResponse(Call<Dipendente> call, Response<Dipendente> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(GestioneDipendenti.this, "Dipendente inserito!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(GestioneDipendenti.this, "Dipendente già esistente.", Toast.LENGTH_SHORT).show();

                        }
                    }

                    @Override
                    public void onFailure(Call<Dipendente> call, Throwable t) {
                        Toast.makeText(GestioneDipendenti.this, "Dipendente non inserito.", Toast.LENGTH_SHORT).show();
                        Logger.getLogger(GestioneDipendenti.class.getName()).log(Level.SEVERE, "Errore!", t);

                    }
                });


            });

        }
    }

    private boolean checkValidation() {
        boolean validation=true;

        if(nomeDip.getText().toString().trim().length()<1 || cognomeDip.getText().toString().trim().length()<1 || cellulareDip.getText().toString().length()<1 || emailDip.getText().toString().length()<1)
        {
            Toast.makeText(GestioneDipendenti.this,"Uno dei campi può essere vuoto!",Toast.LENGTH_LONG).show();
            validation=false;
        }
        return validation;

    }

}


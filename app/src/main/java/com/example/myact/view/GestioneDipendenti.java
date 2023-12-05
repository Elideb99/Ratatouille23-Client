package com.example.myact.view;

import static com.example.myact.R.*;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myact.model.Dipendente;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.DipendenteAPI;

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
                boolean validation=checkValidation();
                if (validation) {

                    String nome = String.valueOf(nomeDip.getText());
                    String cognome = String.valueOf(cognomeDip.getText());
                    String cellulare = String.valueOf(cellulareDip.getText());
                    String email = String.valueOf(emailDip.getText());
                    String attività = String.valueOf(spinnerAttività.getSelectedItem());
                    String incarico = String.valueOf(spinnerIncarico.getSelectedItem());

                    Dipendente dipendente=new Dipendente();
                    dipendente.setNomeDipendente(nome);
                    dipendente.setCognomeDipendente(cognome);
                    dipendente.setTelefonoDipendente(cellulare);
                    dipendente.setEmailDipendente(email);
                    dipendente.setIncaricoDipendente(incarico);
                    dipendente.setAttivitàDipendente(attività);


                    DipendenteAPI dipendenteAPI = BaseEndPoint.retrofit.create(DipendenteAPI.class);
                    dipendenteAPI.inserisciDipendente(dipendente);

                    Call<Map> putData = dipendenteAPI.inserisciDipendente(dipendente);
                    putData.enqueue(new Callback<Map>() {
                        @Override
                        public void onResponse(Call<Map> call, Response<Map> response) {
                            try {

                                if (response.isSuccessful()) {
                                    Toast.makeText(GestioneDipendenti.this, "Dipendente inserito!", Toast.LENGTH_SHORT).show();
                                } else {

                                    String errorBody = response.errorBody().string();
                                    Toast.makeText(GestioneDipendenti.this, "Errore: " + errorBody, Toast.LENGTH_SHORT).show();

                                }
                            } catch (Exception e) {
                                Toast.makeText(GestioneDipendenti.this, "Errore.", Toast.LENGTH_SHORT).show();

                            }
                        }
                        @Override
                        public void onFailure(Call<Map> call, Throwable t) {
                            Logger.getLogger(GestioneDipendenti.class.getName()).log(Level.SEVERE, "Errore!", t);

                        }
                    });




                }
            }
        });

    }



    private boolean checkValidation() {
        boolean validation=true;

        if(nomeDip.getText().toString().trim().length()<1 || cognomeDip.getText().toString().trim().length()<1
                || cellulareDip.getText().toString().length()!=10 ||(emailDip.getText().toString().length()>1 && !isValidEmail(emailDip.getText().toString())))
        {
            Toast.makeText(GestioneDipendenti.this,"Errore!",Toast.LENGTH_LONG).show();
            validation=false;
        }
        return validation;

    }

    private boolean isValidEmail(String email) {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

}


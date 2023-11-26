package com.example.myact;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.adapter.AttivitaAdapter;
import com.example.myact.model.Attivita;
import com.example.myact.retrofit.AttivitaAPI;
import com.example.myact.retrofit.BaseEndPoint;
import com.github.dhaval2404.imagepicker.ImagePicker;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AggiungiAttivita extends AppCompatActivity {

    Button aggiungiattività,modificaattività;
    EditText nomeact,indirizzoact,cittaact,telefonoact,tipoact;
    ImageView addimage;
    boolean validation = checkValidation();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aggiungi_attivita);

        Intent intent=getIntent();

        aggiungiattività=findViewById(R.id.aggiungiaattivitabutton);
        modificaattività=findViewById(R.id.modificaattivitabutton);
        nomeact=findViewById(R.id.nomeattivitainput);
        indirizzoact=findViewById(R.id.indirizzoinput);
        cittaact=findViewById(R.id.cittainput);
        telefonoact=findViewById(R.id.telefonoinput);
        tipoact=findViewById(R.id.tipoinput);
        addimage=findViewById(R.id.uploadimage);



        if(intent.getExtras()!=null)
        {
            Attivita attivitaextras=(Attivita)intent.getSerializableExtra("attivita");
            nomeact.setText(attivitaextras.getNomeAttivita());
            indirizzoact.setText(attivitaextras.getIndirizzoAttivita());
            cittaact.setText(attivitaextras.getCittaAttivita());
            telefonoact.setText(attivitaextras.getTelefonoAttivita());
            tipoact.setText(attivitaextras.getTipoAttivita());
        }


        addimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ImagePicker.with(AggiungiAttivita.this)
                        .crop()
                        .compress(1024)
                        .maxResultSize(1080, 1080)
                        .start();
            }
        });

        modificaattività.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (validation) {

                String nomeAttivita=String.valueOf(nomeact.getText());
                String indirizzo=String.valueOf(indirizzoact.getText());
                String citta=String.valueOf(cittaact.getText());
                String telefono=String.valueOf(telefonoact.getText());
                String tipo=String.valueOf(tipoact.getText());

                Attivita attivita=new Attivita();
                attivita.setNomeAttivita(nomeAttivita);
                attivita.setIndirizzoAttivita(indirizzo);
                attivita.setCittaAttivita(citta);
                attivita.setTelefonoAttivita(telefono);
                attivita.setTipoAttivita(tipo);

                AttivitaAPI attivitaAPI=BaseEndPoint.retrofit.create(AttivitaAPI.class);
                attivitaAPI.modificaAttivita(attivita);
                Call<Attivita> updatedata=attivitaAPI.modificaAttivita(attivita);
                updatedata.enqueue(new Callback<Attivita>() {
                    @Override
                    public void onResponse(Call<Attivita> call, Response<Attivita> response) {
                        try{
                            if(response.isSuccessful())
                            {
                                Toast.makeText(AggiungiAttivita.this, "Update effettuato!", Toast.LENGTH_SHORT).show();

                            }
                            else
                            {
                                Toast.makeText(AggiungiAttivita.this,"Update fallito.",Toast.LENGTH_SHORT).show();


                            }
                        }catch (Exception e)
                        {
                            Toast.makeText(AggiungiAttivita.this,"Errore.",Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Attivita> call, Throwable t) {
                        Logger.getLogger(AggiungiAttivita.class.getName()).log(Level.SEVERE,"Errore!",t);

                    }
                });

            }
            }
        });





        aggiungiattività.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (validation) {
                    String nomeAttivita = String.valueOf(nomeact.getText());
                    String indirizzo = String.valueOf(indirizzoact.getText());
                    String citta = String.valueOf(cittaact.getText());
                    String telefono = String.valueOf(telefonoact.getText());
                    String tipo = String.valueOf(tipoact.getText());

                    Attivita attivita = new Attivita();
                    attivita.setNomeAttivita(nomeAttivita);
                    attivita.setIndirizzoAttivita(indirizzo);
                    attivita.setCittaAttivita(citta);
                    attivita.setTelefonoAttivita(telefono);
                    attivita.setTipoAttivita(tipo);

                    AttivitaAPI attivitaAPI = BaseEndPoint.retrofit.create(AttivitaAPI.class);
                    attivitaAPI.aggiungiAttivita(attivita);
                    Call<Map> postdata = attivitaAPI.aggiungiAttivita(attivita);
                    postdata.enqueue(new Callback<Map>() {
                        @Override
                        public void onResponse(Call<Map> call, Response<Map> response) {
                            if (response.isSuccessful()) {
                                if (response.isSuccessful()) {
                                    Toast.makeText(AggiungiAttivita.this, "Attività aggiunta!", Toast.LENGTH_SHORT).show();

                                } else {
                                    Toast.makeText(AggiungiAttivita.this, "Attività già esistente.", Toast.LENGTH_SHORT).show();

                                }
                            }
                        }

                        @Override
                        public void onFailure(Call<Map> call, Throwable t) {
                            Toast.makeText(AggiungiAttivita.this, "Attività non inserita.", Toast.LENGTH_SHORT).show();
                            Logger.getLogger(AggiungiAttivita.class.getName()).log(Level.SEVERE, "Errore!", t);
                        }
                    });
                }
            }
        });



    }
    private boolean checkValidation() {
        boolean validation=true;
        if(nomeact.getText().toString().trim().length()<1 || indirizzoact.getText().toString().trim().length()<1 ||
                cittaact.getText().toString().trim().length()<1 || telefonoact.getText().toString().trim().length()<1 || tipoact.getText().toString().trim().length()<1 )
        {
            Toast.makeText(AggiungiAttivita.this,"Uno dei campi può essere vuoto!",Toast.LENGTH_LONG).show();
            validation=false;
        }
        return validation;
    }




    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Uri uri=data.getData();
        addimage.setImageURI(uri);
    }

}
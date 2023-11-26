package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;

import com.example.myact.model.Dipendente;
import com.example.myact.retrofit.AdminAPI;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.DipendenteAPI;

import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ModificaDipendenti extends AppCompatActivity {

    EditText nomeDip,emailDip;
    EditText attivitàdip,incaricodip;
    Button buttonmodifica,buttonelimina;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modifica_dipendenti);
        Intent intent=getIntent();


        nomeDip=findViewById(R.id.nomeDip);
        emailDip=findViewById(R.id.emailDip);
        attivitàdip=findViewById(R.id.attivitàDip);
        incaricodip=findViewById(R.id.incaricoDip);



        if(intent.getExtras()!=null)
        {
            Dipendente dipendente=(Dipendente)intent.getSerializableExtra("data");
            nomeDip.setText(dipendente.getNomeDipendente());
            emailDip.setText(dipendente.getEmailDipendente());
            attivitàdip.setText(dipendente.getAttivitàDipendente());
            incaricodip.setText(dipendente.getIncaricoDipendente());


            
        }




        buttonmodifica=findViewById(R.id.buttonmodifica);
        buttonmodifica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Dipendente dipendente=new Dipendente();
                String nome_dip=String.valueOf(nomeDip.getText());
                String email_dip=String.valueOf(emailDip.getText());
                String incarico_dip=String.valueOf(incaricodip.getText());
                String attività_dip=String.valueOf(attivitàdip.getText());


                dipendente.setNomeDipendente(nome_dip);
                dipendente.setEmailDipendente(email_dip);
                dipendente.setIncaricoDipendente(incarico_dip);
                dipendente.setAttivitàDipendente(attività_dip);

                DipendenteAPI dipendenteApi= BaseEndPoint.retrofit.create(DipendenteAPI.class);
                dipendenteApi.updateDipendente(dipendente);
                Call<Dipendente> updateDip=dipendenteApi.updateDipendente(dipendente);
                updateDip.enqueue(new Callback<Dipendente>() {
                    @Override
                    public void onResponse(Call<Dipendente> call, Response<Dipendente> response) {
                        if(!response.isSuccessful()){
                            return;
                        }
                        Toast.makeText(ModificaDipendenti.this,"Modifica effettuata!", Toast.LENGTH_SHORT).show();
                    }


                    @Override
                    public void onFailure(Call<Dipendente> call, Throwable t) {
                        Toast.makeText(ModificaDipendenti.this,"Errore!", Toast.LENGTH_SHORT).show();
                    }
                });



            }
        });

        buttonelimina=findViewById(R.id.buttonelimina);
        buttonelimina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Dipendente dipendente=new Dipendente();
                String nome=String.valueOf(nomeDip.getText());
                String email=String.valueOf(emailDip.getText());
                String incarico=String.valueOf(incaricodip.getText());
                String attività=String.valueOf(attivitàdip.getText());


                dipendente.setNomeDipendente(nome);
                dipendente.setEmailDipendente(email);
                dipendente.setIncaricoDipendente(incarico);
                dipendente.setAttivitàDipendente(attività);


                DipendenteAPI dipendenteAPI= BaseEndPoint.retrofit.create(DipendenteAPI.class);
                dipendenteAPI.eliminaDipendente(email);
                Call<ResponseBody> delete= dipendenteAPI.eliminaDipendente(email);
                delete.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                            if(!response.isSuccessful())
                            {
                                return;
                            }

                          Toast.makeText(ModificaDipendenti.this, "Eliminazione effettuata!", Toast.LENGTH_SHORT).show();


                    }


                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {

                        Toast.makeText(ModificaDipendenti.this, "Errore: "+t, Toast.LENGTH_SHORT).show();
                    }
                });



            }
        });






    }




}
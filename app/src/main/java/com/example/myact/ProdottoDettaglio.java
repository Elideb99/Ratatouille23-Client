package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.model.Elemento;
import com.example.myact.model.ElementoDetails;
import com.example.myact.model.ElementoDetailsDTO;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.ElementoAPI;
import com.example.myact.retrofit.ElementoDAPI;

import java.util.logging.Level;
import java.util.logging.Logger;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProdottoDettaglio extends AppCompatActivity {

    EditText nome,quantità,note;
    Button aggiungi,modifica;
    TextView tavolo,codice,txt;
    public static final String TIPOTAVOLO="TIPOTAVOLO";
    String numerotavolo;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prodotto_dettaglio);

        Exception exception=new Exception();

        Intent intent=getIntent();
        Intent intent1=getIntent();
        nome=findViewById(R.id.nomeprodotto);
        quantità=findViewById(R.id.quantitaprodotto);
        note=findViewById(R.id.noteprodotto);
        codice=findViewById(R.id.codiceprodotto);
        txt=findViewById(R.id.txtcodiceprodotto);


        tavolo=findViewById(R.id.tipotavolo);
        numerotavolo=intent.getStringExtra(TIPOTAVOLO);
        tavolo.setText(numerotavolo);




        if (intent != null) {
            Elemento elemento = (Elemento) intent.getSerializableExtra("elemento");
            if (elemento != null) {
                nome.setText(elemento.getNome());
            } else {

                System.out.println("Errore :"+exception);
            }
        }

        if (intent1 != null) {
            ElementoDetailsDTO elementoDetailsDTO = (ElementoDetailsDTO) intent1.getSerializableExtra("data");
            if (elementoDetailsDTO != null) {

                txt.setText("Codice prodotto:");
                codice.setText(String.valueOf(elementoDetailsDTO.getId()));
                nome.setText(elementoDetailsDTO.getFk_elemento());
                note.setText(elementoDetailsDTO.getNote());
                quantità.setText(String.valueOf(elementoDetailsDTO.getQuantita()));
            } else {
                System.out.println("Errore :"+exception);
            }
        }
        modifica=findViewById(R.id.modificaprodottobutton);
        modifica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String quantitap=String.valueOf(quantità.getText());
                String notep=String.valueOf(note.getText());
                String tavolop=String.valueOf(tavolo.getText());
                String nomep=String.valueOf(nome.getText());

                int code= Integer.parseInt(codice.getText().toString());


                ElementoDetailsDTO elementoDetailsDTO=new ElementoDetailsDTO();
                elementoDetailsDTO.setFk_elemento(nomep);
                elementoDetailsDTO.setNote(notep);
                elementoDetailsDTO.setQuantita(Integer.parseInt(quantitap));
                elementoDetailsDTO.setTavolo(tavolop);
                elementoDetailsDTO.setId(code);


                ElementoDAPI elementoDAPI= BaseEndPoint.retrofit.create(ElementoDAPI.class);
                Call<ResponseBody> update=elementoDAPI.modificaElementoDetails(code,elementoDetailsDTO);
                update.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        if(response.isSuccessful())
                        {
                            Toast.makeText(ProdottoDettaglio.this, "Prodotto modificato!", Toast.LENGTH_SHORT).show();

                        }
                        else {
                            Toast.makeText(ProdottoDettaglio.this, "Prodotto già esistente.", Toast.LENGTH_SHORT).show();

                        }
                    }


                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        Logger.getLogger(ProdottoDettaglio.class.getName()).log(Level.SEVERE,"Errore!",t);
                    }
                });


            }
        });




        aggiungi=findViewById(R.id.aggiungiprodottobutton);
        aggiungi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String quantitap=String.valueOf(quantità.getText());
                String notep=String.valueOf(note.getText());
                String tavolop=String.valueOf(tavolo.getText());
                String nomep=String.valueOf(nome.getText());


                ElementoDetails elementoDetails=new ElementoDetails();
                Elemento elemento=new Elemento();
                elementoDetails.setQuantita(Integer.parseInt(quantitap));
                elementoDetails.setNote(notep);
                elementoDetails.setTavolo(tavolop);

                elemento.setNome(nomep);
                elementoDetails.setElem(elemento);

                ElementoDAPI elementoDAPI= BaseEndPoint.retrofit.create(ElementoDAPI.class);
                elementoDAPI.aggiungiElementoDetails(elementoDetails,nomep);

                Call<ElementoDetails> post=elementoDAPI.aggiungiElementoDetails(elementoDetails,nomep);
                post.enqueue(new Callback<ElementoDetails>() {
                    @Override
                    public void onResponse(Call<ElementoDetails> call, Response<ElementoDetails> response) {
                        if(response.isSuccessful())
                        {
                            Toast.makeText(ProdottoDettaglio.this, "Piatto inserito!", Toast.LENGTH_SHORT).show();

                        }
                        else {
                            Toast.makeText(ProdottoDettaglio.this, "Piatto già esistente.", Toast.LENGTH_SHORT).show();

                        }
                    }

                    @Override
                    public void onFailure(Call<ElementoDetails> call, Throwable t) {
                        Logger.getLogger(ProdottoDettaglio.class.getName()).log(Level.SEVERE,"Errore!",t);

                    }
                });








            }


        });







    }

}
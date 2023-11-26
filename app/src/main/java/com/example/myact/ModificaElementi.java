package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.model.Elemento;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.DipendenteAPI;
import com.example.myact.retrofit.ElementoAPI;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ModificaElementi extends AppCompatActivity {

    EditText nomepiatto,prezzopiatto,ingredienti,allergeni;
    Button buttonmodifica,buttonelimina;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modifica_elementi);

        Intent intent=getIntent();
        nomepiatto=findViewById(R.id.nomepiattom);
        prezzopiatto=findViewById(R.id.prezzopiattom);
        ingredienti=findViewById(R.id.ingredientipiattom);
        allergeni=findViewById(R.id.allergenipiattom);


        if(intent.getExtras()!=null)
        {
            Elemento elemento=(Elemento)intent.getSerializableExtra("elemento");
            nomepiatto.setText(elemento.getNome());
            prezzopiatto.setText(String.valueOf(elemento.getPrezzo()));
            ingredienti.setText(elemento.getIngredienti());
            allergeni.setText(elemento.getAllergeni());

        }


        buttonmodifica=findViewById(R.id.buttonmodificaelem);
        buttonmodifica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Elemento elemento=new Elemento();
                String nome=String.valueOf(nomepiatto.getText());
                String prezzo=String.valueOf(prezzopiatto.getText());
                String ingre=String.valueOf(ingredienti.getText());
                String allerg=String.valueOf(allergeni.getText());

                elemento.setNome(nome);
                elemento.setPrezzo(Float.parseFloat(prezzo));
                elemento.setIngredienti(ingre);
                elemento.setAllergeni(allerg);

                ElementoAPI elementoAPI= BaseEndPoint.retrofit.create(ElementoAPI.class);
                elementoAPI.updateElemento(elemento);
                Call<Elemento> update=elementoAPI.updateElemento(elemento);

                update.enqueue(new Callback<Elemento>() {
                    @Override
                    public void onResponse(Call<Elemento> call, Response<Elemento> response) {
                        try{
                            if(response.isSuccessful())
                            {
                                Toast.makeText(ModificaElementi.this,"Update effettuato",Toast.LENGTH_SHORT).show();
                            }
                            else
                            {
                                Toast.makeText(ModificaElementi.this,"Update fallito",Toast.LENGTH_SHORT).show();

                            }
                        }catch (Exception e)
                        {
                            Toast.makeText(ModificaElementi.this,"Errore",Toast.LENGTH_SHORT).show();


                        }
                    }

                    @Override
                    public void onFailure(Call<Elemento> call, Throwable t) {
                        Toast.makeText(ModificaElementi.this,"Errore",Toast.LENGTH_SHORT).show();

                    }
                });


            }
        });
        buttonelimina=findViewById(R.id.buttoneliminaelem);
        buttonelimina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Elemento elemento=new Elemento();
                String nome=String.valueOf(nomepiatto.getText());
                String prezzo=String.valueOf(prezzopiatto.getText());
                String ingre=String.valueOf(ingredienti.getText());
                String allerg=String.valueOf(allergeni.getText());

                elemento.setNome(nome);
                elemento.setPrezzo(Float.parseFloat(prezzo));
                elemento.setIngredienti(ingre);
                elemento.setAllergeni(allerg);


                ElementoAPI elementoAPI= BaseEndPoint.retrofit.create(ElementoAPI.class);
                elementoAPI.eliminaElemento(elemento);
                Call<ResponseBody> elimina=elementoAPI.eliminaElemento(elemento);
                elimina.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        try{
                            if(response.isSuccessful())
                            {
                                Toast.makeText(ModificaElementi.this,"Eliminazione effettuata",Toast.LENGTH_SHORT).show();
                            }
                            else
                            {
                                Toast.makeText(ModificaElementi.this,"Eliminazione fallita",Toast.LENGTH_SHORT).show();

                            }
                        }catch (Exception e)
                        {
                            Toast.makeText(ModificaElementi.this,"Errore",Toast.LENGTH_SHORT).show();


                        }
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        Toast.makeText(ModificaElementi.this,"Errore",Toast.LENGTH_SHORT).show();
                    }
                });


            }
        });
    }
}
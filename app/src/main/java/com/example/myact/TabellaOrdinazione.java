package com.example.myact;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.adapter.ElementoDAdapter;
import com.example.myact.model.Elemento;
import com.example.myact.model.ElementoDetails;
import com.example.myact.model.ElementoDetailsDTO;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.ElementoDAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TabellaOrdinazione extends AppCompatActivity implements ElementoDAdapter.SelectedElementoD, ElementoDAdapter.SelectedElementoDelete {

    TextView tavolo;
    RecyclerView recyclerView;

    String t;
    public static final String TIPO="TIPO";

    private ArrayList<ElementoDetails> ordinazioni;
    ElementoDAdapter elementoDAdapter;
    ElementoDetails elementoDetails=new ElementoDetails();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabella_ordinazione);


        recyclerView=findViewById(R.id.recyclerviewordinazione);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        tavolo=findViewById(R.id.texttavolo);
        Intent intent=getIntent();
        t=intent.getStringExtra(TIPO);
        tavolo.setText(t);

        loadOrdinazione();




    }

    private void loadOrdinazione() {

        String numerotavolo=tavolo.getText().toString();

        ElementoDAPI elementoDAPI= BaseEndPoint.retrofit.create(ElementoDAPI.class);
        elementoDAPI.getElementoByfk(numerotavolo).enqueue(new Callback<List<ElementoDetailsDTO>>() {
            @Override
            public void onResponse(Call<List<ElementoDetailsDTO>> call, Response<List<ElementoDetailsDTO>> response) {
                populateListView(response.body());
            }

            @Override
            public void onFailure(Call<List<ElementoDetailsDTO>> call, Throwable t) {
                Toast.makeText(TabellaOrdinazione.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void populateListView(List<ElementoDetailsDTO> elementoDetailsList) {
        ordinazioni=new ArrayList<>();
        ordinazioni.addAll(ordinazioni);
        elementoDAdapter=new ElementoDAdapter(elementoDetailsList,this,this);
        recyclerView.setAdapter(elementoDAdapter);

        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        elementoDAdapter.notifyDataSetChanged();
    }


    @Override
    public void selectedElementoD(ElementoDetailsDTO elementoDetails) {
        t=tavolo.getText().toString();
        Intent intent= new Intent(this,ProdottoDettaglio.class);
        intent.putExtra("data",elementoDetails);
        intent.putExtra(ProdottoDettaglio.TIPOTAVOLO,t);
        startActivity(intent);

    }

    @Override
    public void selectedElementoDelete(ElementoDetailsDTO elementoDetails) {
        new AlertDialog.Builder(this)
                .setTitle("Exit!")
                .setMessage("Sei sicuro di voler eliminare l'ordinazione?")
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();

                        delete();
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .create().show();
    }

    private void delete()
    {
        String numerotavolo=tavolo.getText().toString();
        TextView listanomi=findViewById(R.id.listanomeord);
        TextView listanote=findViewById(R.id.listanoteord);
        TextView listaquantita=findViewById(R.id.listaquantitaord);

        String nome=String.valueOf(listanomi.getText());
        String note=String.valueOf(listanote.getText());
        String quantita=String.valueOf(listaquantita.getText());

        ElementoDetailsDTO elementoDetailsDTO=new ElementoDetailsDTO();
        elementoDetailsDTO.setFk_elemento(nome);
        elementoDetailsDTO.setNote(note);
        elementoDetailsDTO.setQuantita(Integer.parseInt(quantita));
        elementoDetailsDTO.setTavolo(numerotavolo);


        ElementoDAPI elementoDAPI= BaseEndPoint.retrofit.create(ElementoDAPI.class);
        elementoDAPI.deleteElementoDetails(numerotavolo,elementoDetailsDTO).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if(response.isSuccessful())
                {
                    Toast.makeText(TabellaOrdinazione.this, "Ordinazione eliminata!", Toast.LENGTH_SHORT).show();

                }
                else {
                    Toast.makeText(TabellaOrdinazione.this, "Errore.", Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Logger.getLogger(TabellaOrdinazione.class.getName()).log(Level.SEVERE,"Errore!",t);

            }
        });



    }
}
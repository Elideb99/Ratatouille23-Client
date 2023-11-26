package com.example.myact;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.adapter.AvvisiAdapter;
import com.example.myact.model.Avvisi;
import com.example.myact.retrofit.AdminAPI;
import com.example.myact.retrofit.AvvisiAPI;
import com.example.myact.retrofit.BaseEndPoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TabellaAvvisi extends AppCompatActivity implements AvvisiAdapter.SelectedAvvisi {

    private Button apriavvisi;
    private ArrayList<Avvisi> avvisis;

    AvvisiAdapter adapter;
    RecyclerView recyclerView;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabella_avvisi);

        loadAvvisi();
        recyclerView=findViewById(R.id.recyclerviewavvisi);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        apriavvisi=findViewById(R.id.buttonapriaggiungiavvisi);
        apriavvisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openAggiungiAvvisi();
            }
        });
    }

    private void loadAvvisi() {
        AvvisiAPI avvisiAPI= BaseEndPoint.retrofit.create(AvvisiAPI.class);
        avvisiAPI.visualizzaAvvisi().enqueue(new Callback<List<Avvisi>>() {
            @Override
            public void onResponse(Call<List<Avvisi>> call, Response<List<Avvisi>> response) {
                populateListView(response.body());
            }

            @Override
            public void onFailure(Call<List<Avvisi>> call, Throwable t) {
                Toast.makeText(TabellaAvvisi.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();
            }
        });
    }



    private void populateListView(List<Avvisi> avvisiList) {
        avvisis=new ArrayList<>();
        avvisis.addAll(avvisiList);
        adapter=new AvvisiAdapter(avvisiList,this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));

        adapter.notifyDataSetChanged();



    }

    private void openAggiungiAvvisi() {

        Intent intent = new Intent(this, AggiungiAvvisi.class);
        startActivity(intent);

    }

    @Override
    public void selectedAvvisi(Avvisi avvisi) {
        new AlertDialog.Builder(this)
                .setTitle("Exit!")
                .setMessage("Sei sicuro di voler eliminare l'avviso?")
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();

                        deleteAvviso();
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .create().show();
    }

    private void deleteAvviso() {

        TextView listatitoli=findViewById(R.id.listatitoloavvisi);
        TextView listadescrizioni=findViewById(R.id.listadescrizioneavvisi);
        TextView listadate=findViewById(R.id.listadataavvisi);

        Avvisi avvisi=new Avvisi();
        String titolo=String.valueOf(listatitoli.getText());
        String descrizione=String.valueOf(listadescrizioni.getText());
        String data=String.valueOf(listadate.getText());

        avvisi.setTitoloAvvisi(titolo);
        avvisi.setDescrizioneAvvisi(descrizione);
        avvisi.setDataAvvisi(data);


        AvvisiAPI avvisiAPI= BaseEndPoint.retrofit.create(AvvisiAPI.class);
        avvisiAPI.eliminaAvvisi(titolo);

        Call<ResponseBody> deletecall= avvisiAPI.eliminaAvvisi(titolo);
        deletecall.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if(!response.isSuccessful())
                {
                    return;
                }
                Toast.makeText(TabellaAvvisi.this, "Eliminazione effettuata!", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

                Toast.makeText(TabellaAvvisi.this, "Errore: "+t, Toast.LENGTH_SHORT).show();
            }
        });


    }
}
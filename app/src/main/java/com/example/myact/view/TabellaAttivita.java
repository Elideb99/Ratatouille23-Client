package com.example.myact.view;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.adapter.AttivitaAdapter;
import com.example.myact.model.Attivita;
import com.example.myact.presenter.retrofit.AttivitaAPI;
import com.example.myact.presenter.retrofit.BaseEndPoint;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TabellaAttivita extends AppCompatActivity implements AttivitaAdapter.SelectedAttivita, AttivitaAdapter.EditAttivita {

    Button aggiungiact;

    private RecyclerView recyclerViewattivita;
    private ArrayList<Attivita> attivitas;
    AttivitaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabella_attivita);

        loadAttivita();
        aggiungiact=findViewById(R.id.buttonaggiungiattivita);
        aggiungiact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openAggiungiAttivita();
            }
        });

        recyclerViewattivita=findViewById(R.id.recyclerviewattivita);
        recyclerViewattivita.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewattivita.setHasFixedSize(true);





    }

    private void loadAttivita() {
        AttivitaAPI attivitaAPI = BaseEndPoint.retrofit.create(AttivitaAPI.class);
        attivitaAPI.visualizzaAttivita().enqueue(new Callback<List<Attivita>>() {
            @Override
            public void onResponse(Call<List<Attivita>> call, Response<List<Attivita>> response) {
                populateListView(response.body());
            }

            @Override
            public void onFailure(Call<List<Attivita>> call, Throwable t) {
                Toast.makeText(TabellaAttivita.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });


    }

    private void populateListView(List<Attivita> attivitaList) {
        attivitas=new ArrayList<>();
        attivitas.addAll(attivitaList);
        adapter=new AttivitaAdapter(attivitaList,this,this);
        recyclerViewattivita.setAdapter(adapter);

        recyclerViewattivita.setLayoutManager(new LinearLayoutManager(recyclerViewattivita.getContext()));
        adapter.notifyDataSetChanged();

    }

    private void openAggiungiAttivita() {
        Intent intent = new Intent(this, AggiungiAttivita.class);
        startActivity(intent);


    }


    @Override
    public void selectedAttivita(Attivita attivita) {

        new AlertDialog.Builder(this)
                .setTitle("Exit!")
                .setMessage("Sei sicuro di voler eliminare l'attività?")
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        deleteAttivita(attivita);
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .create().show();
    }

    private void deleteAttivita(Attivita attivita) {

        AttivitaAPI attivitaAPI=BaseEndPoint.retrofit.create(AttivitaAPI.class);
        attivitaAPI.eliminaAttivita(attivita.getNomeAttivita()).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if(response.isSuccessful())
                {
                    Toast.makeText(TabellaAttivita.this, "Attività eliminata!", Toast.LENGTH_SHORT).show();
                    loadAttivita();
                }
                else {
                    Toast.makeText(TabellaAttivita.this, "Errore.", Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Logger.getLogger(TabellaAttivita.class.getName()).log(Level.SEVERE,"Errore!",t);

            }
        });
    }

    @Override
    public void editAttivita(Attivita attivita) {
        startActivity(new Intent(TabellaAttivita.this,AggiungiAttivita.class).putExtra("attivita",attivita));
    }
}
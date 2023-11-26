package com.example.myact;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.TestLooperManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.adapter.AttivitaAdapter;
import com.example.myact.model.Attivita;
import com.example.myact.retrofit.AttivitaAPI;
import com.example.myact.retrofit.BaseEndPoint;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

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

                        deleteAttivita();
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .create().show();
    }

    private void deleteAttivita() {

        Attivita attivita=new Attivita();

        TextView listanome=findViewById(R.id.listanomeattivita);
        TextView listaindirizzo=findViewById(R.id.listaindirizzoattivita);
        TextView listatelefono=findViewById(R.id.listatelefonoattivita);

        String nome=String.valueOf(listanome.getText());
        String indirizzo=String.valueOf(listaindirizzo.getText());
        String telefono=String.valueOf(listatelefono.getText());

        attivita.setNomeAttivita(nome);
        attivita.setIndirizzoAttivita(indirizzo);
        attivita.setTelefonoAttivita(telefono);

        AttivitaAPI attivitaAPI=BaseEndPoint.retrofit.create(AttivitaAPI.class);
        attivitaAPI.eliminaAttivita(nome);
        Call<ResponseBody> deletecall=attivitaAPI.eliminaAttivita(nome);
        deletecall.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if(!response.isSuccessful())
                {
                    return;
                }
                Toast.makeText(TabellaAttivita.this, "Eliminazione effettuata!", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(TabellaAttivita.this, "Errore: "+t, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void editAttivita(Attivita attivita) {
        startActivity(new Intent(TabellaAttivita.this,AggiungiAttivita.class).putExtra("attivita",attivita));
    }
}
package com.example.myact;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.example.myact.adapter.AvvisiAdapter;
import com.example.myact.model.Avvisi;
import com.example.myact.retrofit.AvvisiAPI;
import com.example.myact.retrofit.BaseEndPoint;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AvvisiDipendente extends AppCompatActivity implements AvvisiAdapter.SelectedAvvisi {

    RecyclerView recyclerView;
    AvvisiAdapter adapter;
    private ArrayList<Avvisi> avvisis;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_avvisi_dipendente);

        loadAvvisi();
        recyclerView=findViewById(R.id.recyclerviewavvisidipendente);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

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
                Toast.makeText(AvvisiDipendente.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();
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

    @Override
    public void selectedAvvisi(Avvisi avvisi) {


    }
}
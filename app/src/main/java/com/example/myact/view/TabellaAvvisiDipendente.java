package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.adapter.AvvisiAdapter;
import com.example.myact.model.Avvisi;
import com.example.myact.presenter.adapter.AvvisiAdapterDip;
import com.example.myact.presenter.retrofit.AvvisiAPI;
import com.example.myact.presenter.retrofit.BaseEndPoint;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TabellaAvvisiDipendente extends AppCompatActivity implements AvvisiAdapterDip.SelectedAvvisiDip{

    RecyclerView recyclerView;
    AvvisiAdapterDip adapter;
    private ArrayList<Avvisi> avvisis;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabella_avvisi_dipendente);

        loadAvvisi();
        recyclerView=findViewById(R.id.recyclerviewavvisidipendente);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAvvisi();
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
                Toast.makeText(TabellaAvvisiDipendente.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void populateListView(List<Avvisi> avvisiListdip) {
        avvisis=new ArrayList<>();
        avvisis.addAll(avvisiListdip);
        adapter=new AvvisiAdapterDip(avvisiListdip,this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));

        adapter.notifyDataSetChanged();

    }

    @Override
    public void selectedAvvisiDip(Avvisi avvisi) {

    }
}
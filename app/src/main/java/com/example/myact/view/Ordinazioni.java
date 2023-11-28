package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.adapter.OrdinazioniAdapter;
import com.example.myact.model.ElementoDetails;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.ElementoDAPI;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Ordinazioni extends AppCompatActivity implements OrdinazioniAdapter.SelectedOrdinazioni{

    private ArrayList<ElementoDetails> list;
    RecyclerView ordinazioni;
    OrdinazioniAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ordinazioni);
        loadOrdinazioni();
        ordinazioni=findViewById(R.id.tabellaordinazioni);
        ordinazioni.setLayoutManager(new LinearLayoutManager(this));


    }

    private void loadOrdinazioni() {
        ElementoDAPI elementoDAPI= BaseEndPoint.retrofit.create(ElementoDAPI.class);
        elementoDAPI.visualizzaElementod().enqueue(new Callback<List<ElementoDetails>>() {
            @Override
            public void onResponse(Call<List<ElementoDetails>> call, Response<List<ElementoDetails>> response) {
                populateListView(response.body());
            }

            @Override
            public void onFailure(Call<List<ElementoDetails>> call, Throwable t) {
                Toast.makeText(Ordinazioni.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });
    }

    private void populateListView(List<ElementoDetails> ordinazionilist) {
        list=new ArrayList<>();
        list.addAll(ordinazionilist);
        adapter=new OrdinazioniAdapter(ordinazionilist,this);
        ordinazioni.setAdapter(adapter);
        ordinazioni.setLayoutManager(new LinearLayoutManager(ordinazioni.getContext()));
        adapter.notifyDataSetChanged();

    }

    @Override
    public void selectedOrdinazioni(Ordinazioni ordinazioni) {

    }
}
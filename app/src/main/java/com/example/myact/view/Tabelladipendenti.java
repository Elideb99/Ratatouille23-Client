package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.adapter.DipendenteAdapter;
import com.example.myact.model.Dipendente;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.DipendenteAPI;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Tabelladipendenti extends AppCompatActivity implements DipendenteAdapter.SelectedUser {

    FloatingActionButton plusbutton;

    private RecyclerView recyclerView;
    private SearchView searchView;
    DipendenteAdapter dipendenteAdapter;

    private ArrayList<Dipendente> listafiltrata;
    private ArrayList<Dipendente> dipendenti;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabelladipendenti);

        loadDipendenti();




        plusbutton=findViewById(R.id.plusbutton);
        plusbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openGestioneDip();

            }
        });

        recyclerView=findViewById(R.id.tabelladipendenti);
       recyclerView.setLayoutManager(new LinearLayoutManager(this));
       recyclerView.setHasFixedSize(true);

        searchView=findViewById(R.id.search_view);
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDipendenti();
    }


    private void filterList(String nomedipendente) {

        listafiltrata= new ArrayList<Dipendente>();
        for(Dipendente dipendente: dipendenti)
        {
            if(dipendente.getNomeDipendente().toLowerCase().contains(nomedipendente.toLowerCase()))
            {
                searchView.setVisibility(View.VISIBLE);
                listafiltrata.add(dipendente);
            }

            dipendenteAdapter.setFilteredList(listafiltrata);

            if(listafiltrata.isEmpty())
            {
                searchView.setVisibility(View.VISIBLE);

            }
        }



    }


    private void loadDipendenti()
    {

        DipendenteAPI dipendenteAPI= BaseEndPoint.retrofit.create(DipendenteAPI.class);
        dipendenteAPI.visualizzaTuttiDipendenti().enqueue(new Callback<List<Dipendente>>() {
            @Override
            public void onResponse(Call<List<Dipendente>> call, Response<List<Dipendente>> response) {
                populateListView(response.body());

            }

            @Override
            public void onFailure(Call<List<Dipendente>> call, Throwable t) {

                Toast.makeText(Tabelladipendenti.this,"Caricamento fallito dei dipendenti!",Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void populateListView(List<Dipendente> dipendenteList) {

        dipendenti=new ArrayList<>();
        dipendenti.addAll(dipendenteList);
        dipendenteAdapter=new DipendenteAdapter(dipendenteList, this);

        recyclerView.setAdapter(dipendenteAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        searchView.setVisibility(View.VISIBLE);
        dipendenteAdapter.notifyDataSetChanged();





    }






    public void openGestioneDip()
    {
        Intent intent=new Intent(this, GestioneDipendenti.class);
        startActivity(intent);

    }


    @Override
    public void selectedUser(Dipendente dipendente) {
        startActivity(new Intent(Tabelladipendenti.this, ModificaDipendenti.class).putExtra("data",dipendente));
    }



}
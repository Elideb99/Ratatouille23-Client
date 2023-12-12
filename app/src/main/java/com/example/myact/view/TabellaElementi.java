package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.adapter.ElementoAdapter;
import com.example.myact.model.CategoriaPiatto;
import com.example.myact.model.Elemento;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.ElementoAPI;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TabellaElementi extends AppCompatActivity implements ElementoAdapter.SelectedElemento {

    public static final String NOMECATEGORIA="NOMECATEGORIA";
    TextView nomecategoria;
    String nome;

    private RecyclerView recyclerView;
    private SearchView searchView;


    FloatingActionButton plusbutton;

    private ArrayList<Elemento> listafiltrata;
    private ArrayList<Elemento> elementi;
    ElementoAdapter elementoAdapter;

    String nomecat;







    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabella_elementi);


        nomecategoria=findViewById(R.id.nomecategoria);
        Intent intent=getIntent();
        nome=intent.getStringExtra(NOMECATEGORIA);
        nomecategoria.setText(nome);


        plusbutton=findViewById(R.id.plusbuttonantipasto);
        plusbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openGestioneElemento();

            }
        });

        recyclerView=findViewById(R.id.tabellaelementi);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadElementi();
        searchView=findViewById(R.id.search_viewantipasti);
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return false;
            }
        });


    }

    @Override
    protected void onResume() {
        super.onResume();
        loadElementi();
    }


    private void openGestioneElemento() {

        nomecat=nomecategoria.getText().toString();

        Intent intent=new Intent(this,GestioneElemento.class);
        intent.putExtra(GestioneElemento.NOMECATEGORIA,nomecat);
        startActivity(intent);

    }

    private void filterList(String nomepiatto) {

        listafiltrata=new ArrayList<Elemento>();
        for(Elemento elemento: elementi)
        {
            if(elemento.getNome().toLowerCase().contains(nomepiatto.toLowerCase()))
            {
                searchView.setVisibility(View.VISIBLE);
                listafiltrata.add(elemento);
            }

            elementoAdapter.setFilteredListElemento(listafiltrata);

            if(listafiltrata.isEmpty())
            {
                searchView.setVisibility(View.VISIBLE);
            }

        }


    }

    private void loadElementi() {
        String categoria=nomecategoria.getText().toString();

        ElementoAPI elementoAPI= BaseEndPoint.retrofit.create(ElementoAPI.class);
        elementoAPI.visualizzaElementoByCategoria(CategoriaPiatto.valueOf(categoria)).enqueue(new Callback<List<Elemento>>() {
            @Override
            public void onResponse(Call<List<Elemento>> call, Response<List<Elemento>> response) {
                populateListView(response.body());
            }

            @Override
            public void onFailure(Call<List<Elemento>> call, Throwable t) {
            Toast.makeText(TabellaElementi.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });

    }

    private void populateListView(List<Elemento> elementoList) {
        elementi=new ArrayList<>();
        elementi.addAll(elementoList);
        elementoAdapter=new ElementoAdapter(elementoList,this);
        recyclerView.setAdapter(elementoAdapter);

        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        searchView.setVisibility(View.VISIBLE);
        elementoAdapter.notifyDataSetChanged();


    }


    @Override
    public void selectedElemento(Elemento elemento) {
        startActivity(new Intent(TabellaElementi.this, ModificaElementi.class).putExtra("elemento",elemento));
    }
}
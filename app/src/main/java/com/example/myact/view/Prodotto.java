package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.adapter.ElementoAdapter;
import com.example.myact.presenter.adapter.ElementoTradottoAdapter;
import com.example.myact.model.CategoriaPiatto;
import com.example.myact.model.Elemento;
import com.example.myact.model.ElementoTradotto;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.ElementoAPI;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Prodotto extends AppCompatActivity implements ElementoAdapter.SelectedElemento {

    TextView nomecategoria;
    public static final String NOMECATEGORIA="NOMECATEGORIA";
    String nome;

    private RecyclerView recyclerView;
    private ArrayList<Elemento> elementi;
    private ArrayList<ElementoTradotto> elementoTradottos;
    ElementoAdapter elementoAdapter;
    ElementoTradottoAdapter elementoTradottoAdapter;

    public static final String TIPO="TIPO";
    String tipotavolo;
    TextView tavolo;
    ImageView uk,italy;




    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prodotto);

        nomecategoria=findViewById(R.id.textprodotto);
        Intent intent=getIntent();
        nome=intent.getStringExtra(NOMECATEGORIA);
        nomecategoria.setText(nome);




        recyclerView=findViewById(R.id.tabellaprodotti);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        tavolo=findViewById(R.id.tipotavoloprodotto);
        tipotavolo=intent.getStringExtra(TIPO);
        tavolo.setText(tipotavolo);
        loadElementiItaly();

        uk=findViewById(R.id.buttonuk);
        uk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadElementiUk();
            }
        });
        italy=findViewById(R.id.italy);
        italy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadElementiItaly();
            }
        });




    }

    private void loadElementiUk() {
        String categoria=nomecategoria.getText().toString();

        ElementoAPI elementoAPI= BaseEndPoint.retrofit.create(ElementoAPI.class);
        elementoAPI.visualizzaElementoByLingua(CategoriaPiatto.valueOf(categoria)).enqueue(new Callback<List<ElementoTradotto>>() {
            @Override
            public void onResponse(Call<List<ElementoTradotto>> call, Response<List<ElementoTradotto>> response) {
                populateListViewInglese(response.body());
            }

            @Override
            public void onFailure(Call<List<ElementoTradotto>> call, Throwable t) {
                Toast.makeText(Prodotto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });
    }

    private void loadElementiItaly() {
        String categoria=nomecategoria.getText().toString();

        ElementoAPI elementoAPI= BaseEndPoint.retrofit.create(ElementoAPI.class);
        elementoAPI.visualizzaElementoByCategoria(CategoriaPiatto.valueOf(categoria)).enqueue(new Callback<List<Elemento>>() {
            @Override
            public void onResponse(Call<List<Elemento>> call, Response<List<Elemento>> response) {
                populateListView(response.body());
            }

            @Override
            public void onFailure(Call<List<Elemento>> call, Throwable t) {
                Toast.makeText(Prodotto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });

    }




    private void populateListView(List<Elemento> elementoList) {
        elementi=new ArrayList<>();
        elementi.addAll(elementoList);
        elementoAdapter=new ElementoAdapter(elementoList,this);
        recyclerView.setAdapter(elementoAdapter);

        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        elementoAdapter.notifyDataSetChanged();


    }

    private void populateListViewInglese(List<ElementoTradotto> elementoTradottoList) {
        elementoTradottos=new ArrayList<>();
        elementoTradottos.addAll(elementoTradottoList);
        elementoTradottoAdapter=new ElementoTradottoAdapter(elementoTradottoList);
        recyclerView.setAdapter(elementoTradottoAdapter);

        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        elementoTradottoAdapter.notifyDataSetChanged();


    }


    @Override
    public void selectedElemento(Elemento elemento) {

        tipotavolo=tavolo.getText().toString();
        Intent intent=new Intent(this,ProdottoDettaglio.class);
        intent.putExtra(ProdottoDettaglio.TIPOTAVOLO,tipotavolo);
        intent.putExtra("elemento",elemento);
        startActivity(intent);
    }




}
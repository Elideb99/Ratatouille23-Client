package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.model.CategoriaPiatto;
import com.example.myact.model.Elemento;
import com.example.myact.model.LinguaPiatto;
import com.example.myact.model.MenuSup;
import com.example.myact.presenter.retrofit.AutocompleteAPI;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.ElementoAPI;
import com.example.myact.presenter.retrofit.MenuSupAPI;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GestioneElemento extends AppCompatActivity {

    Spinner spinnermenu;
    Button buttoninserisci;
    EditText prezzo, ingredienti, allergeni;
    TextView lingua;

    AutoCompleteTextView nome;
    Context context=this;
    TextView nomecategoriaelemento;

    public static final String NOMECATEGORIA="NOMECATEGORIA";
    String nomec;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestione_elemento);

        nomecategoriaelemento=findViewById(R.id.nomecategoriaelemento);

        lingua=findViewById(R.id.lingua);
        lingua.setText("ITALIANO");

        nome=findViewById(R.id.nomepiatto);
        prezzo = findViewById(R.id.prezzopiatto);
        ingredienti = findViewById(R.id.ingredientipiatto);
        allergeni = findViewById(R.id.allergenipiatto);
        Intent intent=getIntent();
        nomec=intent.getStringExtra(NOMECATEGORIA);
        nomecategoriaelemento.setText(nomec);

        spinnermenu = findViewById(R.id.spinnerMenu);
        load();

        nome = findViewById(R.id.nomepiatto);
        autocompletename();

        buttoninserisci = findViewById(R.id.buttoninseriscielemento);
        buttoninserisci.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                boolean validation=checkValidation();
                if (validation) {


                    Elemento elemento = new Elemento();
                    String nomep = String.valueOf(nome.getText());
                    String ingredientip = String.valueOf(ingredienti.getText());
                    String prezzop = String.valueOf(prezzo.getText());
                    String allergenip = String.valueOf(allergeni.getText());
                    String nomecategoriael=String.valueOf(nomecategoriaelemento.getText());
                    String linguael = String.valueOf(lingua.getText());
                    String menu = String.valueOf(spinnermenu.getSelectedItem());

                    elemento.setNome(nomep);
                    elemento.setIngredienti(ingredientip);
                    elemento.setPrezzo(Float.parseFloat(prezzop));
                    elemento.setAllergeni(allergenip);
                    elemento.setCategoria(CategoriaPiatto.valueOf(nomecategoriael));
                    elemento.setLingua(LinguaPiatto.valueOf(linguael));
                    elemento.setMenu(menu);


                    ElementoAPI elementoAPI = BaseEndPoint.retrofit.create(ElementoAPI.class);
                    elementoAPI.aggiungiElemento(elemento, menu);

                    Call<Elemento> postdata = elementoAPI.aggiungiElemento(elemento, menu);
                    postdata.enqueue(new Callback<Elemento>() {
                        @Override
                        public void onResponse(Call<Elemento> call, Response<Elemento> response) {
                            if (response.isSuccessful()) {
                                Toast.makeText(GestioneElemento.this, "Piatto inserito!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(GestioneElemento.this, "Errore!", Toast.LENGTH_SHORT).show();

                            }
                        }

                        @Override
                        public void onFailure(Call<Elemento> call, Throwable t) {
                            Toast.makeText(GestioneElemento.this, "Piatto non inserito.", Toast.LENGTH_SHORT).show();
                            Logger.getLogger(GestioneElemento.class.getName()).log(Level.SEVERE, "Errore!", t);
                        }
                    });


                }

            }
        });

    }

    private void autocompletename() {
        AutocompleteAPI api = BaseEndPoint.retrofit.create(AutocompleteAPI.class);

        Call<List<String>> call = api.autocomplete();
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if (response.isSuccessful()) {
                    List<String> suggestions = response.body();

                    if (suggestions != null && !suggestions.isEmpty()) {
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_dropdown_item_1line, suggestions);
                        nome.setAdapter(adapter);
                    } else {
                        System.out.println("La lista è vuota!");
                    }


                    nome.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            String selectedSuggestion = (String) parent.getItemAtPosition(position);
                            nome.setText(selectedSuggestion);
                        }
                    });
                } else {
                    String errorMessage = "Errore sconosciuto";

                    if (response.errorBody() != null) {
                        try {
                            errorMessage = response.errorBody().string();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    Log.e("API Error", errorMessage);


                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Logger.getLogger(GestioneElemento.class.getName()).log(Level.SEVERE, "Caricamento fallito!", t);

            }
        });

    }


    private void load() {
        MenuSupAPI menuSupAPI = BaseEndPoint.retrofit.create(MenuSupAPI.class);
        Call<List<String>> call = menuSupAPI.getMapping();
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<String> menuSups = response.body();
                    menuSups.add(0, "---SELEZIONA MENU---");

                    ArrayAdapter<MenuSup> adapter = new ArrayAdapter(GestioneElemento.this,
                            android.R.layout.simple_spinner_dropdown_item, menuSups);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnermenu.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Logger.getLogger(GestioneElemento.class.getName()).log(Level.SEVERE, "Caricamento fallito!", t);
            }
        });
    }



    private boolean checkValidation() {
        boolean validation=true;

        if(prezzo.getText().toString().trim().length()<1 || nome.getText().toString().trim().length()<1)
        {
            Toast.makeText(GestioneElemento.this,"Uno dei campi può essere vuoto!",Toast.LENGTH_LONG).show();
            validation=false;
        }
        return validation;
    }
}



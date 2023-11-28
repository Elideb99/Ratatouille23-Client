package com.example.myact.view;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.presenter.adapter.MenuSupAdapter;
import com.example.myact.model.MenuSup;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.MenuSupAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AggiungiMenu extends AppCompatActivity implements MenuSupAdapter.SelectedMenu {

    RecyclerView recyclerViewmenu;
    EditText inseriscimenu;
    Button conferma;

    private ArrayList<MenuSup> menuSups;
    MenuSupAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aggiungi_menu);

        loadMenu();
        recyclerViewmenu = findViewById(R.id.recyclerviewmenu);
        recyclerViewmenu.setLayoutManager(new LinearLayoutManager(this));

        inseriscimenu = findViewById(R.id.menuinput);
        conferma = findViewById(R.id.buttonaggiungimenu);
        conferma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                aggiungiMenu();

            }
        });

    }

    private void aggiungiMenu() {
        MenuSup menuSup = new MenuSup();
        String nome = String.valueOf(inseriscimenu.getText());

        if (!nome.isEmpty()) {
            menuSup.setNomeMenu(nome);
            MenuSupAPI menuSupAPI = BaseEndPoint.retrofit.create(MenuSupAPI.class);
            menuSupAPI.save(menuSup).enqueue(new Callback<MenuSup>() {
                @Override
                public void onResponse(Call<MenuSup> call, Response<MenuSup> response) {
                    if (response.isSuccessful()) {
                        if (response.isSuccessful()) {
                            Toast.makeText(AggiungiMenu.this, "Menu aggiunto!", Toast.LENGTH_SHORT).show();


                        } else {
                            Toast.makeText(AggiungiMenu.this, "Menu già esistente.", Toast.LENGTH_SHORT).show();

                        }
                    }
                }

                @Override
                public void onFailure(Call<MenuSup> call, Throwable t) {
                    Logger.getLogger(AggiungiMenu.class.getName()).log(Level.SEVERE, "Errore!", t);
                }
            });
        }

    }

    private void loadMenu() {
        MenuSupAPI menuSupAPI = BaseEndPoint.retrofit.create(MenuSupAPI.class);
        menuSupAPI.visualizzaMenu().enqueue(new Callback<List<MenuSup>>() {
            @Override
            public void onResponse(Call<List<MenuSup>> call, Response<List<MenuSup>> response) {
                populateListView(response.body());
            }

            @Override
            public void onFailure(Call<List<MenuSup>> call, Throwable t) {
                Toast.makeText(AggiungiMenu.this, "Caricamento fallito", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void populateListView(List<MenuSup> menuSupList) {
        menuSups = new ArrayList<>();
        menuSups.addAll(menuSupList);
        adapter = new MenuSupAdapter(menuSupList, this);
        recyclerViewmenu.setAdapter(adapter);
        recyclerViewmenu.setLayoutManager(new LinearLayoutManager(recyclerViewmenu.getContext()));

        adapter.notifyDataSetChanged();
    }

    @Override
    public void selectedMenu(MenuSup menuSup) {
        new AlertDialog.Builder(this)
                .setTitle("Exit!")
                .setMessage("Sei sicuro di voler eliminare il menù?")
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();

                        deleteMenu();
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .create().show();
    }

    private void deleteMenu() {
        MenuSup menuSup = new MenuSup();
        TextView listanomi = findViewById(R.id.listanomemenu);
        TextView listaid = findViewById(R.id.listaidmenu);

        String nome = String.valueOf(listanomi.getText());
        int id = Integer.parseInt(listaid.getText().toString());


        menuSup.setNomeMenu(nome);
        menuSup.setIdMenu(id);

        MenuSupAPI menuSupAPI = BaseEndPoint.retrofit.create(MenuSupAPI.class);
        menuSupAPI.delete(id).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if(!response.isSuccessful())
                {
                    return;
                }
                Toast.makeText(AggiungiMenu.this, "Eliminazione effettuata!", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(AggiungiMenu.this, "Errore: "+t, Toast.LENGTH_SHORT).show();

            }


        });
    }
}


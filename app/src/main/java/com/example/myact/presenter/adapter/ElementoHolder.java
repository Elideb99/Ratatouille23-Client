package com.example.myact.presenter.adapter;


import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;

public class ElementoHolder extends RecyclerView.ViewHolder {

    TextView nome,prezzo,ingredienti;

    public ElementoHolder(@NonNull View itemView)
    {
        super(itemView);
        nome=itemView.findViewById(R.id.listanomeelementi);
        prezzo=itemView.findViewById(R.id.listaprezzielementi);
        ingredienti=itemView.findViewById(R.id.listaingredientielementi);

    }
}

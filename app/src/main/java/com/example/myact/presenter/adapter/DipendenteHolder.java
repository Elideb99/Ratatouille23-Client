package com.example.myact.presenter.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;


public class DipendenteHolder extends RecyclerView.ViewHolder  {

    TextView nome,attività, incarico;


    public DipendenteHolder(@NonNull View itemView) {
        super(itemView);
        nome=itemView.findViewById(R.id.listanomedipendenti);
        attività=itemView.findViewById(R.id.listaattivitàdipendenti);
        incarico=itemView.findViewById(R.id.listaincaricodipendenti);


    }


}

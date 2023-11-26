package com.example.myact.adapter;


import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.TabellaAvvisi;

public class AvvisiHolder extends RecyclerView.ViewHolder{

    TextView titolo,descrizione,data;
    ImageView deleteimage,visibilityimage;





    public AvvisiHolder(@NonNull View itemView) {
        super(itemView);

        titolo=itemView.findViewById(R.id.listatitoloavvisi);
        descrizione=itemView.findViewById(R.id.listadescrizioneavvisi);
        data=itemView.findViewById(R.id.listadataavvisi);
        deleteimage=itemView.findViewById(R.id.deleteimage);
        visibilityimage=itemView.findViewById(R.id.visibilityimage);


    }



}

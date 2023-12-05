package com.example.myact.presenter.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;

public class AvvisiHolderDip extends RecyclerView.ViewHolder{


    TextView titolo,descrizione,data;
    ImageView visibilityimage;

    public AvvisiHolderDip(@NonNull View itemView) {
        super(itemView);

        titolo=itemView.findViewById(R.id.listatitoloavvisidip);
        descrizione=itemView.findViewById(R.id.listadescrizioneavvisidip);
        data=itemView.findViewById(R.id.listadataavvisidip);
        visibilityimage=itemView.findViewById(R.id.visibilityimagedip);

    }
}

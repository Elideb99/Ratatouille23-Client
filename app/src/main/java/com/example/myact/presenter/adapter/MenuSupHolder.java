package com.example.myact.presenter.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;

public class MenuSupHolder extends RecyclerView.ViewHolder {
    TextView nome,id;
    ImageView deleteimage;

    public MenuSupHolder(@NonNull View itemView) {
        super(itemView);
        nome=itemView.findViewById(R.id.listanomemenu);
        id=itemView.findViewById(R.id.listaidmenu);
        deleteimage=itemView.findViewById(R.id.deleteimagemenu);
    }
}

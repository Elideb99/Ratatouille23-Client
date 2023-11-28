package com.example.myact.presenter.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;

public class ElementoDHolder extends RecyclerView.ViewHolder {

    TextView nome,note,quantita;
    ImageView editimage,deleteimage;

    public ElementoDHolder(@NonNull View itemView) {
        super(itemView);
        nome=itemView.findViewById(R.id.listanomeord);
        note=itemView.findViewById(R.id.listanoteord);
        quantita=itemView.findViewById(R.id.listaquantitaord);
        editimage=itemView.findViewById(R.id.editimage);
        deleteimage=itemView.findViewById(R.id.deleteimageord);
    }
}

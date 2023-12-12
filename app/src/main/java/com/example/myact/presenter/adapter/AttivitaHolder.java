package com.example.myact.presenter.adapter;

import android.media.Image;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;

import org.w3c.dom.Text;

public class AttivitaHolder extends RecyclerView.ViewHolder {

    TextView nome,indirizzo,telefono;
    ImageView deleteattivita,editattivita,image;



    public AttivitaHolder(@NonNull View itemView) {
        super(itemView);
        nome=itemView.findViewById(R.id.listanomeattivita);
        indirizzo=itemView.findViewById(R.id.listaindirizzoattivita);
        telefono=itemView.findViewById(R.id.listatelefonoattivita);
        deleteattivita=itemView.findViewById(R.id.deleteattivita);
        editattivita=itemView.findViewById(R.id.editattivita);



    }


}

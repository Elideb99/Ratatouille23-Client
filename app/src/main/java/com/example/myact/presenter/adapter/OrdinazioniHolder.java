package com.example.myact.presenter.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;

public class OrdinazioniHolder extends RecyclerView.ViewHolder{

    TextView id,tavolo,quantita;

    public OrdinazioniHolder(@NonNull View itemView) {
        super(itemView);
        id=itemView.findViewById(R.id.listaidpiattitot);
        tavolo=itemView.findViewById(R.id.listatavolitot);
        quantita=itemView.findViewById(R.id.listaquantitatot);
    }
}

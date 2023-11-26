package com.example.myact.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.example.myact.Ordinazioni;
import com.example.myact.R;
import com.example.myact.model.Avvisi;
import com.example.myact.model.ElementoDetails;
import com.example.myact.model.ElementoDetailsDTO;

import java.util.List;

public class OrdinazioniAdapter extends RecyclerView.Adapter<OrdinazioniHolder>{

    private List<ElementoDetails> ordinazioniList;
    private SelectedOrdinazioni selectedOrdinazioni;


    public OrdinazioniAdapter(List<ElementoDetails> ordinazioniList, SelectedOrdinazioni selectedOrdinazioni) {
        this.ordinazioniList = ordinazioniList;
        this.selectedOrdinazioni=selectedOrdinazioni;
    }


    @NonNull
    @Override
    public OrdinazioniHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.lista_totordinazioni_item,parent,false);

        return new OrdinazioniHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrdinazioniHolder holder, int position) {

        ElementoDetails elementoDetails=ordinazioniList.get(position);
        holder.id.setText(String.valueOf(elementoDetails.getIdElementod()));
        holder.quantita.setText(String.valueOf(elementoDetails.getQuantita()));
        holder.tavolo.setText(elementoDetails.getTavolo());
    }

    @Override
    public int getItemCount() {
        return ordinazioniList.size();
    }

    public interface SelectedOrdinazioni
    {
        void selectedOrdinazioni(Ordinazioni ordinazioni);
    }
}

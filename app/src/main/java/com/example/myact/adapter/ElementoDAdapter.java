package com.example.myact.adapter;


import android.sax.Element;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.model.Elemento;
import com.example.myact.model.ElementoDetails;
import com.example.myact.model.ElementoDetailsDTO;

import java.util.List;

public class ElementoDAdapter extends RecyclerView.Adapter<ElementoDHolder>{

    private List<ElementoDetailsDTO> elementoDetailsList;
    private SelectedElementoD selectedElementoD;
    private SelectedElementoDelete selectedElementoDelete;





    public ElementoDAdapter(List<ElementoDetailsDTO> elementoDetailsList, SelectedElementoD selectedElementoD,SelectedElementoDelete selectedElementoDelete) {
        this.elementoDetailsList = elementoDetailsList;
        this.selectedElementoD = selectedElementoD;
        this.selectedElementoDelete=selectedElementoDelete;

    }

    @NonNull
    @Override
    public ElementoDHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.lista_ord_items,parent,false);

        return new ElementoDHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ElementoDHolder holder, int position) {
        ElementoDetailsDTO elementoDetailsDTO=elementoDetailsList.get(position);

        holder.nome.setText(elementoDetailsDTO.getFk_elemento());
        holder.note.setText(elementoDetailsDTO.getNote());
        holder.quantita.setText(String.valueOf(elementoDetailsDTO.getQuantita()));
        holder.editimage.setOnClickListener(view -> {
            selectedElementoD.selectedElementoD(elementoDetailsList.get(position));
        });
        holder.deleteimage.setOnClickListener(view -> {
            selectedElementoDelete.selectedElementoDelete(elementoDetailsList.get(position));

        });


    }

    public interface SelectedElementoD{
        void selectedElementoD(ElementoDetailsDTO elementoDetails);
    }
    public interface SelectedElementoDelete{
        void selectedElementoDelete(ElementoDetailsDTO elementoDetails);
    }

    @Override
    public int getItemCount() {
        return elementoDetailsList.size();
    }
}

package com.example.myact.presenter.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.model.Elemento;

import java.util.List;

public class ElementoAdapter extends RecyclerView.Adapter<ElementoHolder> {


    private List<Elemento> elementoList;

    private SelectedElemento selectedElemento;



    public ElementoAdapter(List<Elemento> elementoList,SelectedElemento selectedElemento) {
        this.elementoList = elementoList;
        this.selectedElemento=selectedElemento;

    }

    @NonNull
    @Override
    public ElementoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.lista_elementi_item,parent,false);

        return new ElementoHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ElementoHolder holder, int position) {
        Elemento elemento=elementoList.get(position);

        holder.nome.setText(elemento.getNome());
        holder.prezzo.setText(String.valueOf(elemento.getPrezzo()));
        holder.ingredienti.setText(elemento.getIngredienti());
        holder.itemView.setOnClickListener(view -> {
            selectedElemento.selectedElemento(elementoList.get(position));
        });
    }


    @Override
    public int getItemCount() {
        return elementoList.size();
    }

    public interface SelectedElemento{
        void selectedElemento(Elemento elemento);
    }

    public void setFilteredListElemento(List<Elemento> filteredListElemento)
    {
        this.elementoList=filteredListElemento;
        notifyDataSetChanged();
    }
}

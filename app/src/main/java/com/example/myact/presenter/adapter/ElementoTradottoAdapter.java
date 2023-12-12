package com.example.myact.presenter.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.model.Elemento;
import com.example.myact.model.ElementoTradotto;

import java.util.List;

public class ElementoTradottoAdapter extends RecyclerView.Adapter<ElementoHolder> {

    private List<ElementoTradotto> elementoTradottoList;



    public ElementoTradottoAdapter(List<ElementoTradotto> elementoTradottoList) {
        this.elementoTradottoList = elementoTradottoList;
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
        ElementoTradotto elementoTradotto=elementoTradottoList.get(position);
        holder.nome.setText(elementoTradotto.getNome());
        holder.prezzo.setText("");
        holder.ingredienti.setText(elementoTradotto.getIngredienti());
    }

    @Override
    public int getItemCount() {
        return elementoTradottoList.size();
    }
}

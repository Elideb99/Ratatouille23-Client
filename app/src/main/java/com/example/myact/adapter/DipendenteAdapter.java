package com.example.myact.adapter;

import android.content.Context;
import android.content.Intent;
import android.telecom.Call;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.GestioneDipendenti;
import com.example.myact.MainActivity;
import com.example.myact.ModificaDipendenti;
import com.example.myact.R;
import com.example.myact.Tabelladipendenti;
import com.example.myact.model.Dipendente;

import java.util.ArrayList;
import java.util.List;

public class DipendenteAdapter extends RecyclerView.Adapter<DipendenteHolder> {

    private List<Dipendente> dipendenteList;


    private SelectedUser selectedUser;






    public DipendenteAdapter(List<Dipendente> dipendenteList,SelectedUser selectedUser) {
        this.dipendenteList = dipendenteList;
        this.selectedUser=selectedUser;


    }

    @NonNull
    @Override
    public DipendenteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {


        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_dipendenti_item,parent,false);




        return new DipendenteHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DipendenteHolder holder,  int position) {
    Dipendente dipendente=dipendenteList.get(position);
        holder.nome.setText(dipendente.getNomeDipendente());
        holder.attività.setText(dipendente.getAttivitàDipendente());
        holder.incarico.setText(dipendente.getIncaricoDipendente());
        holder.itemView.setOnClickListener(view -> {
            selectedUser.selectedUser(dipendenteList.get(position));
        });



    }




    @Override
    public int getItemCount() {

        return dipendenteList.size();
    }





    public interface SelectedUser{
        void selectedUser(Dipendente dipendente);

   }

   public void setFilteredList(List<Dipendente> filteredList)
   {
       this.dipendenteList=filteredList;
       notifyDataSetChanged();


   }





}

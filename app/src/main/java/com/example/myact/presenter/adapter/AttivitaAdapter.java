package com.example.myact.presenter.adapter;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.model.Attivita;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AttivitaAdapter extends RecyclerView.Adapter<AttivitaHolder> {

        private List<Attivita> attivitaList;
        private SelectedAttivita selectedAttivita;
        private EditAttivita editAttivita;





        public AttivitaAdapter(List<Attivita> attivitaList, SelectedAttivita selectedAttivita, EditAttivita editAttivita)
        {
            this.attivitaList=attivitaList;
            this.selectedAttivita=selectedAttivita;
            this.editAttivita=editAttivita;

        }






        @NonNull
        @Override
        public AttivitaHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_attivita_item,parent,false);




            return new AttivitaHolder(view);
        }


        @Override
        public void onBindViewHolder(@NonNull AttivitaHolder holder, int position) {

            Attivita attivita=attivitaList.get(position);
            holder.nome.setText(attivita.getNomeAttivita());
            holder.indirizzo.setText(attivita.getIndirizzoAttivita());
            holder.telefono.setText(attivita.getTelefonoAttivita());





            holder.deleteattivita.setOnClickListener(view -> {
                selectedAttivita.selectedAttivita(attivitaList.get(position));
            });
            holder.editattivita.setOnClickListener(view -> {
                editAttivita.editAttivita(attivitaList.get(position));
            });

        }

        public interface SelectedAttivita
        {
            void selectedAttivita(Attivita attivita);
        }

        public interface EditAttivita
        {
            void editAttivita(Attivita attivita);
        }


        @Override
        public int getItemCount() {
            return attivitaList.size();
        }

}

package com.example.myact.presenter.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.model.Avvisi;
import com.example.myact.view.TabellaAvvisiDipendente;

import org.w3c.dom.Text;

import java.util.List;

public class AvvisiAdapterDip extends RecyclerView.Adapter<AvvisiHolderDip> {

    private List<Avvisi> avvisiListdip;
    boolean visualizzato=false;

    private SelectedAvvisiDip selectedAvvisiDip;



    public AvvisiAdapterDip(List<Avvisi> avvisiListdip, SelectedAvvisiDip selectedAvvisiDip) {
        this.avvisiListdip = avvisiListdip;
        this.selectedAvvisiDip=selectedAvvisiDip;

    }

    @NonNull
    @Override
    public AvvisiHolderDip onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
         View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_avvisi_dipendente_item,parent,false);
        return new AvvisiHolderDip(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AvvisiHolderDip holder, int position) {

        Avvisi avvisi=avvisiListdip.get(position);
        holder.titolo.setText(avvisi.getTitoloAvvisi());
        holder.descrizione.setText(avvisi.getDescrizioneAvvisi());
        holder.data.setText(avvisi.getDataAvvisi());
        holder.visibilityimage.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("ResourceAsColor")
            @Override
            public void onClick(View v) {
                visualizzato=true;
                int color=R.color.grigetto;
                holder.itemView.setBackgroundColor(color);
                holder.visibilityimage.setVisibility(View.INVISIBLE);
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder=new AlertDialog.Builder(v.getRootView().getContext());
                View dialogview=LayoutInflater.from(v.getRootView().getContext()).inflate(R.layout.custom_dialog,null);
                TextView titolo;
                TextView descrizione;
                TextView data;
                titolo=dialogview.findViewById(R.id.titoloavv);
                descrizione=dialogview.findViewById(R.id.descrizioneavv);
                data=dialogview.findViewById(R.id.dataavv);

                titolo.setText(avvisi.getTitoloAvvisi());
                descrizione.setText(avvisi.getDescrizioneAvvisi());
                data.setText(avvisi.getDataAvvisi());

                builder.setView(dialogview);
                builder.setCancelable(true);
                builder.show();

            }
        });
    }

    @Override
    public int getItemCount() {
        return avvisiListdip.size();
    }

    public interface SelectedAvvisiDip
    {
        void selectedAvvisiDip(Avvisi avvisi);
    }


}

package com.example.myact.adapter;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.TabellaAvvisi;
import com.example.myact.model.Avvisi;

import org.w3c.dom.Text;

import java.util.List;

public class AvvisiAdapter extends RecyclerView.Adapter<AvvisiHolder>{

    private List<Avvisi> avvisiList;

    private SelectedAvvisi selectedAvvisi;
    boolean visualizzato=false;

    public AvvisiAdapter(List<Avvisi> avvisiList, SelectedAvvisi selectedAvvisi)
    {
        this.avvisiList=avvisiList;
        this.selectedAvvisi=selectedAvvisi;
    }


    @NonNull
    @Override
    public AvvisiHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_avvisi_item,parent,false);


        return new AvvisiHolder(view);
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public void onBindViewHolder(@NonNull AvvisiHolder holder, int position) {
        Avvisi avvisi=avvisiList.get(position);
        holder.titolo.setText(avvisi.getTitoloAvvisi());
        holder.descrizione.setText(avvisi.getDescrizioneAvvisi());
        holder.data.setText(avvisi.getDataAvvisi());
        holder.deleteimage.setOnClickListener(view -> {
                selectedAvvisi.selectedAvvisi(avvisiList.get(position));
            });
        holder.visibilityimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                visualizzato=true;
                int color=R.color.grigetto;
                holder.itemView.setBackgroundColor(color);
                holder.visibilityimage.setVisibility(View.INVISIBLE);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder=new AlertDialog.Builder(view.getRootView().getContext());
                View dialogview=LayoutInflater.from(view.getRootView().getContext()).inflate(R.layout.custom_dialog,null);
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
        return avvisiList.size();
    }


    public interface SelectedAvvisi
    {
        void selectedAvvisi(Avvisi avvisi);
    }

}

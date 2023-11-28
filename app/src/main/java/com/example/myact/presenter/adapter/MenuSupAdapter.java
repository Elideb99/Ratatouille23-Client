package com.example.myact.presenter.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myact.R;
import com.example.myact.model.MenuSup;

import java.util.List;

public class MenuSupAdapter extends RecyclerView.Adapter<MenuSupHolder>{

    private List<MenuSup> menuSupList;
    private SelectedMenu selectedMenu;

    public MenuSupAdapter(List<MenuSup> menuSupList,SelectedMenu selectedMenu) {
        this.menuSupList = menuSupList;
        this.selectedMenu=selectedMenu;
    }

    @NonNull
    @Override
    public MenuSupHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_menu_item,parent,false);
        return new MenuSupHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuSupHolder holder, int position) {
        MenuSup menuSup=menuSupList.get(position);
        holder.nome.setText(menuSup.getNomeMenu());
        holder.id.setText(String.valueOf(menuSup.getIdMenu()));
        holder.deleteimage.setOnClickListener(view -> {
            selectedMenu.selectedMenu(menuSupList.get(position));
        });

    }
    public interface SelectedMenu
    {
        void selectedMenu(MenuSup menuSup);
    }

    @Override
    public int getItemCount() {
        return menuSupList.size();
    }
}

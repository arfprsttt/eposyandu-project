package com.example.eposyanduta;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.databinding.ItemDaftarAnakBinding;

import java.util.List;

public class ChildrenListAdapter extends RecyclerView.Adapter<ChildrenListAdapter.ViewHolder>{

    private List<ChildData> childList;
    private LayoutInflater layoutInflater;
    private Context context;
    private ChildrenListAdapter.OnItemClickListener onItemClickListener;

    public ChildrenListAdapter(Context context, List<ChildData> childrens) {
        this.childList = childrens;
        this.layoutInflater = LayoutInflater.from(context);
        this.context = context;
    }


    @NonNull
    @Override
    public ChildrenListAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Menginflasi layout menggunakan LayoutInflater
        ItemDaftarAnakBinding binding = ItemDaftarAnakBinding.inflate(layoutInflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ChildrenListAdapter.ViewHolder holder, int position) {
        ChildData currentChild = childList.get(position);

        // Set data untuk setiap item
        holder.binding.tvNamaAnak.setText(currentChild.getNamaAnak());
        holder.binding.tvDescAnak.setText("Lahir: " + currentChild.getTanggalLahir() + " - " + currentChild.getJenisKelamin());

        // Set OnClickListener untuk root view
        holder.binding.getRoot().setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(currentChild, v);
            }
        });
    }

    @Override
    public int getItemCount() {
        return (childList != null) ? childList.size() : 0;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(ChildData childData, View view);
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        private final ItemDaftarAnakBinding binding;

        public ViewHolder(ItemDaftarAnakBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

package com.example.eposyanduta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eposyanduta.data.CatatanMotorik;
import com.example.eposyanduta.databinding.ItemDaftarAnakBinding;
import com.example.eposyanduta.databinding.ItemDaftarCatatanBinding;

import java.util.List;

public class CatatanListAdapter extends RecyclerView.Adapter<CatatanListAdapter.ViewHolder>{

    private List<CatatanMotorik> catatanList;
    private LayoutInflater layoutInflater;
    private Context context;
    private OnItemClickListener onItemClickListener;

    public CatatanListAdapter(List<CatatanMotorik> catatanList, Context context) {
        this.catatanList = catatanList;
        this.layoutInflater = LayoutInflater.from(context);
        this.context = context;
    }

    @NonNull
    @Override
    public CatatanListAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDaftarCatatanBinding binding = ItemDaftarCatatanBinding.inflate(layoutInflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CatatanListAdapter.ViewHolder holder, int position) {
        CatatanMotorik catatan = catatanList.get(position);

        holder.binding.tvNamaAnak.setText(catatan.getNamaAnak());
        holder.binding.tvTanggalCatatan.setText(catatan.getTanggal_catatan());
        holder.binding.tvDescCatatan.setText(catatan.getCatatan());

        // Mengatur klik untuk tombol edit
        holder.binding.btnEdit.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.onEditClick(catatan); // Panggil metode edit
            }
        });

        holder.binding.btnDelete.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.onDeleteClick(catatan);
            }
        });
    }

    @Override
    public int getItemCount() {
        return catatanList.size();
    }

    public void setOnItemClickListener(CatatanDetailActivity listener) {
        this.onItemClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(CatatanMotorik catatanMotorik, View view);
        void onEditClick(CatatanMotorik catatanMotorik);
        void onDeleteClick(CatatanMotorik catatanMotorik);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemDaftarCatatanBinding binding;

        public ViewHolder(ItemDaftarCatatanBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

package com.example.eposyanduta;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eposyanduta.data.Kategori;
import com.example.eposyanduta.databinding.ItemKategoriBinding;

import java.util.List;

public class KategoriAdapter extends RecyclerView.Adapter<KategoriAdapter.KategoriViewHolder>{
    private final List<Kategori> kategoriList;
    private final OnCategoryClickListener listener;
    private int selectedPosition = -1; // Untuk menandai kategori yang dipilih

    public KategoriAdapter(List<Kategori> kategoriList, OnCategoryClickListener listener) {
        this.kategoriList = kategoriList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public KategoriAdapter.KategoriViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemKategoriBinding binding = ItemKategoriBinding.inflate(inflater, parent, false);
        return new KategoriViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull KategoriAdapter.KategoriViewHolder holder, int position) {
        Kategori kategori = kategoriList.get(position);
        holder.binding.btnCategory.setText(kategori.getNama());

        // Ubah tampilan jika kategori dipilih
        if (selectedPosition == position) {
            holder.binding.btnCategory.setBackgroundResource(R.drawable.btn_article_cat_selected);
            holder.binding.btnCategory.setTextColor(
                    ContextCompat.getColor(holder.binding.getRoot().getContext(), android.R.color.white));
        } else {
            holder.binding.btnCategory.setBackgroundResource(R.drawable.btn_article_cat_unselected);
            holder.binding.btnCategory.setTextColor(
                    ContextCompat.getColor(holder.binding.getRoot().getContext(), android.R.color.black));
        }

        // Set OnClickListener untuk tombol kategori
        holder.binding.btnCategory.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                int previousPosition = selectedPosition;
                selectedPosition = currentPosition;
                notifyItemChanged(previousPosition); // Reset tampilan kategori sebelumnya
                notifyItemChanged(selectedPosition); // Highlight kategori yang dipilih

                // Panggil listener untuk fetch artikel berdasarkan kategori
                listener.onCategoryClick(kategori);
            }
        });
    }

    @Override
    public int getItemCount() {
        return kategoriList.size();
    }

    public class KategoriViewHolder extends RecyclerView.ViewHolder{
        final ItemKategoriBinding binding;

        public KategoriViewHolder(ItemKategoriBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
    public interface OnCategoryClickListener {
        void onCategoryClick(Kategori kategori);
    }

}

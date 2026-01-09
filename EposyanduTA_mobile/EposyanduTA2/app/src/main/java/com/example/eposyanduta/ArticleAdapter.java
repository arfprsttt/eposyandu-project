package com.example.eposyanduta;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.eposyanduta.data.Article;
import com.example.eposyanduta.databinding.ItemLayoutBinding;

import java.util.List;

public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder>{
    private Context context;
    private List<Article> artikelList;
    private OnItemClickListener onItemClickListener;

    public ArticleAdapter(Context context, List<Article> artikelList) {
        this.context = context;
        this.artikelList = artikelList;
    }
    public void updateArticles(List<Article> newArticles) {
        this.artikelList = newArticles;
        notifyDataSetChanged(); // Beritahu adapter bahwa data set telah berubah
    }

    @NonNull
    @Override
    public ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLayoutBinding binding = ItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ArticleViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ArticleAdapter.ArticleViewHolder holder, int position) {
        Article artikel = artikelList.get(position);

        holder.binding.textViewJudul.setText(artikel.getJudulArtikel());

        // Load image using Glide
        String imageUrl = "https://posyandupujiwidodo.my.id/images/" + artikel.getImageUrl();
        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.baseline_image_search_24)
                .error(R.drawable.baseline_broken_image_24)
                .into(holder.binding.imageViewArtikel);

        // Handle item click
        holder.itemView.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(artikel);
            }
        });

    }

    @Override
    public int getItemCount() {
        return artikelList.size();
    }

    // Custom interface for item click handling
    public interface OnItemClickListener {
        void onItemClick(Article artikel);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public static class ArticleViewHolder extends RecyclerView.ViewHolder {
        private final ItemLayoutBinding binding;

        public ArticleViewHolder(@NonNull ItemLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

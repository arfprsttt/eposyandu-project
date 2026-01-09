package com.example.eposyanduta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.eposyanduta.data.Article;
import com.example.eposyanduta.databinding.ItemLayoutBinding;

import java.util.List;

public class HorizontalArticleAdapter extends RecyclerView.Adapter<HorizontalArticleAdapter.ArticleViewHolder>{
    private final Context context;
    private final List<Article> artikelList;
    private OnItemClickListener onItemClickListener;

    public HorizontalArticleAdapter(Context context, List<Article> artikelList) {
        this.context = context;
        this.artikelList = artikelList;
    }

    @NonNull
    @Override
    public HorizontalArticleAdapter.ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLayoutBinding binding = ItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ArticleViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull HorizontalArticleAdapter.ArticleViewHolder holder, int position) {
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

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(Article artikel);
    }

    public static class ArticleViewHolder extends RecyclerView.ViewHolder {
        private final ItemLayoutBinding binding;

        public ArticleViewHolder(@NonNull ItemLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

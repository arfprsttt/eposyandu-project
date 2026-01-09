package com.example.eposyanduta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eposyanduta.data.DevelopmentData;
import com.example.eposyanduta.databinding.ItemTablePerkembanganBinding;

import java.util.List;

public class PerkembanganListAdapter extends RecyclerView.Adapter<PerkembanganListAdapter.ViewHolder> {

    private List<DevelopmentData> developmentDataList;
    private LayoutInflater layoutInflater;

    private Context context;

    private OnItemClickListener onItemClickListener;

    public PerkembanganListAdapter(Context context, List<DevelopmentData> developmentDataList) {
        this.developmentDataList = developmentDataList;
        this.layoutInflater = LayoutInflater.from(context);
        this.context = context;
    }

    @NonNull
    @Override
    public PerkembanganListAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTablePerkembanganBinding binding = ItemTablePerkembanganBinding.inflate(layoutInflater, parent, false);
        return new PerkembanganListAdapter.ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PerkembanganListAdapter.ViewHolder holder, int position) {
        DevelopmentData currentDevelopment = developmentDataList.get(position);

        holder.binding.tvTanggal.setText(currentDevelopment.getTglPerkembangan());
        holder.binding.tvUsia.setText(String.valueOf(currentDevelopment.getUsia()));
        holder.binding.tvBerat.setText(String.valueOf(currentDevelopment.getBeratPerkembangan()));
        holder.binding.tvTinggi.setText(String.valueOf(currentDevelopment.getTinggiPerkembangan()));
        holder.binding.tvLingkar.setText(String.valueOf(currentDevelopment.getKepalaPerkembangan()));
        holder.binding.tvStatus.setText(currentDevelopment.getStatusStunting());

    }

    @Override
    public int getItemCount() {
        return developmentDataList.size();
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(DevelopmentData developmentData, View view);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        private final ItemTablePerkembanganBinding binding;

        public ViewHolder(ItemTablePerkembanganBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

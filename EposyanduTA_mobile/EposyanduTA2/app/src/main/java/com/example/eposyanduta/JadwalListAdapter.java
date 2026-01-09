package com.example.eposyanduta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eposyanduta.data.Jadwal;
import com.example.eposyanduta.databinding.ItemJadwalBinding;

import java.util.List;

public class JadwalListAdapter extends RecyclerView.Adapter<JadwalListAdapter.ViewHolder>{
    private Context context;
    private List<Jadwal> jadwalList;
    private OnItemClickListener onItemClickListener;

    public JadwalListAdapter(Context context, List<Jadwal> jadwalList) {
        this.context = context;
        this.jadwalList = jadwalList;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(Jadwal jadwalData, View view);
    }

    @NonNull
    @Override
    public JadwalListAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemJadwalBinding binding = ItemJadwalBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull JadwalListAdapter.ViewHolder holder, int position) {
        Jadwal currentJadwal = jadwalList.get(position);

        // Set data untuk setiap item
        holder.binding.tvJudulJadwal.setText(currentJadwal.getJudul());
        holder.binding.tvTanggal.setText(currentJadwal.getTanggal_pemeriksaan());
        holder.binding.tvLokasi.setText(currentJadwal.getLokasi());
        holder.binding.tvKeterangan.setText(currentJadwal.getKeterangan());

    }

    @Override
    public int getItemCount() {
        return jadwalList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemJadwalBinding binding;

        public ViewHolder(ItemJadwalBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

// File: BannerAdapter1.java

package com.example.aplikasiecommerce;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// Glide tidak lagi diperlukan, bisa dihapus jika mau
// import com.bumptech.glide.Glide;

import java.util.List;

public class BannerAdapter1 extends RecyclerView.Adapter<BannerAdapter1.BannerViewHolder> {

    // ▼▼▼ PERBAIKAN 1: Ubah tipe data List dari String menjadi Integer ▼▼▼
    private final List<Integer> bannerImages;

    // ▼▼▼ PERBAIKAN 2: Ubah tipe data di konstruktor ▼▼▼
    public BannerAdapter1(List<Integer> bannerImages) {
        this.bannerImages = bannerImages;
    }

    public static class BannerViewHolder extends RecyclerView.ViewHolder {
        ImageView bannerImage;

        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            bannerImage = itemView.findViewById(R.id.iv_banner_image);
        }
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        // ▼▼▼ PERBAIKAN 3: Ambil ID gambar (Integer) dari list ▼▼▼
        Integer imageResId = bannerImages.get(position);

        // ▼▼▼ PERBAIKAN 4: Gunakan setImageResource untuk memuat gambar dari drawable ▼▼▼
        holder.bannerImage.setImageResource(imageResId);

        // Kode Glide yang lama bisa dihapus atau dikomentari
        // Glide.with(holder.itemView.getContext()).load(imageUrl).into(holder.bannerImage);
    }

    @Override
    public int getItemCount() {
        return bannerImages != null ? bannerImages.size() : 0;
    }
}

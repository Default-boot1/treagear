package com.example.aplikasiecommerce;

import android.view.LayoutInflater;import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// Glide tidak lagi dibutuhkan untuk adapter ini
// import com.bumptech.glide.Glide;

import java.util.List;

public class CategoryAdapter1 extends RecyclerView.Adapter<CategoryAdapter1.CategoryViewHolder> {

    private final List<Category1> categoryList;

    public CategoryAdapter1(List<Category1> categoryList) {
        this.categoryList = categoryList;
    }

    public static class CategoryViewHolder extends RecyclerView.ViewHolder {
        ImageView categoryImage;
        TextView categoryName;

        public CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            categoryImage = itemView.findViewById(R.id.iv_category_image);
            categoryName = itemView.findViewById(R.id.tv_category_name);
        }
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        Category1 category = categoryList.get(position);
        holder.categoryName.setText(category.getName());

        // ▼▼▼ PERBAIKAN: Gunakan setImageResource, bukan Glide ▼▼▼
        holder.categoryImage.setImageResource(category.getImageResId());
        // Jangan lupa untuk memastikan gambar yang dimuat sudah cocok untuk tampilan lingkaran
        // atau gunakan CardView dengan cornerRadius yang besar untuk membuatnya terlihat bulat.
    }

    @Override
    public int getItemCount() {
        return categoryList != null ? categoryList.size() : 0;
    }
}

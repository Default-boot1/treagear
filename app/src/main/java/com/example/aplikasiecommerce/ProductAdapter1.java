package com.example.aplikasiecommerce;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// com.bumptech.glide.Glide tidak lagi diperlukan jika hanya memuat dari drawable
// import com.bumptech.glide.Glide;

import java.util.List;

public class ProductAdapter1 extends RecyclerView.Adapter<ProductAdapter1.ProductViewHolder> {

    private final List<Product1> productList;

    public ProductAdapter1(List<Product1> productList) {
        this.productList = productList;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productBrand;
        TextView productName;
        TextView productPrice;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.iv_product_image);
            productBrand = itemView.findViewById(R.id.tv_product_brand);
            productName = itemView.findViewById(R.id.tv_product_name);
            productPrice = itemView.findViewById(R.id.tv_product_price);
        }
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product1 product = productList.get(position);

        holder.productBrand.setText(product.getBrand());
        holder.productName.setText(product.getName());
        holder.productPrice.setText(product.getPrice());
        holder.productImage.setImageResource(product.getImageResId());

        holder.itemView.setOnClickListener(v -> {
            // Dapatkan konteks dari view
            android.content.Context context = holder.itemView.getContext();

            // Buat Intent untuk memulai ProductDetailActivity
            android.content.Intent intent = new android.content.Intent(context, ProductDetailActivity.class);

            // Kirim data produk melalui Intent
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_BRAND", product.getBrand());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            intent.putExtra("PRODUCT_IMAGE_RES_ID", product.getImageResId());
            intent.putExtra("PRODUCT_DESCRIPTION", product.getDescription());


            // Mulai Activity baru
            context.startActivity(intent);
        });
    }


    @Override
    public int getItemCount() {
        return productList != null ? productList.size() : 0;
    }
}

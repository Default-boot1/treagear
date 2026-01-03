package com.example.aplikasiecommerce;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CheckoutAdapter extends RecyclerView.Adapter<CheckoutAdapter.CheckoutViewHolder> {

    private final List<CartItem> cartItemList;

    public CheckoutAdapter(List<CartItem> cartItemList) {
        this.cartItemList = cartItemList;
    }

    @NonNull
    @Override
    public CheckoutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_checkout_summary, parent, false);
        return new CheckoutViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CheckoutViewHolder holder, int position) {
        CartItem item = cartItemList.get(position);

        // Set Nama dan Kuantitas
        String nameAndQty = item.getQuantity() + "x " + item.getProduct().getName();
        holder.tvItemName.setText(nameAndQty);

        // Set dan Format Total Harga per Item
        // 1. Dapatkan harga sebagai string dan bersihkan
        String priceString = item.getProduct().getPrice()
                .replace("Rp. ", "")
                .replace(".", "");
        int pricePerItem = Integer.parseInt(priceString);

        // 2. Hitung total harga untuk item ini (harga * kuantitas)
        int totalPriceForItem = pricePerItem * item.getQuantity();

        // 3. Format ke mata uang Rupiah
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        holder.tvItemPrice.setText(formatRupiah.format(totalPriceForItem));
    }

    @Override
    public int getItemCount() {
        return cartItemList != null ? cartItemList.size() : 0;
    }

    public static class CheckoutViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemPrice;

        public CheckoutViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_summary_name);
            tvItemPrice = itemView.findViewById(R.id.tv_item_summary_price);
        }
    }
}


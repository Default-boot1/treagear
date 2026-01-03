// File: CartAdapter1.java
package com.example.aplikasiecommerce;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartAdapter1 extends RecyclerView.Adapter<CartAdapter1.CartViewHolder> {

    private final List<CartItem> cartItemList;
    private final Context context;
    private final CartUpdateListener listener; // ▼▼▼ 1. DEKLARASIKAN LISTENER ▼▼▼

    // ▼▼▼ 2. BUAT INTERFACE UNTUK CALLBACK ▼▼▼
    public interface CartUpdateListener {
        void onCartUpdated();
    }

    // ▼▼▼ 3. PERBARUI KONSTRUKTOR UNTUK MENERIMA LISTENER ▼▼▼
    public CartAdapter1(List<CartItem> cartItemList, Context context, CartUpdateListener listener) {
        this.cartItemList = cartItemList;
        this.context = context;
        this.listener = listener; // Inisialisasi listener
    }

    // ViewHolder tidak berubah
    public static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView itemImage;
        TextView itemName, itemPrice, itemQuantity;
        ImageButton increaseButton, decreaseButton;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.iv_cart_item_image);
            itemName = itemView.findViewById(R.id.tv_cart_item_name);
            itemPrice = itemView.findViewById(R.id.tv_cart_item_price);
            itemQuantity = itemView.findViewById(R.id.tv_quantity);
            increaseButton = itemView.findViewById(R.id.btn_increase_quantity);
            decreaseButton = itemView.findViewById(R.id.btn_decrease_quantity);
        }
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem currentItem = cartItemList.get(position);
        Product1 product = currentItem.getProduct();

        holder.itemName.setText(product.getName());
        holder.itemPrice.setText(product.getPrice());
        holder.itemImage.setImageResource(product.getImageResId());
        holder.itemQuantity.setText(String.valueOf(currentItem.getQuantity()));

        // Listener untuk tombol tambah
        holder.increaseButton.setOnClickListener(v -> {
            int quantity = currentItem.getQuantity();
            quantity++;
            currentItem.setQuantity(quantity);
            notifyItemChanged(position);
            listener.onCartUpdated(); // ▼▼▼ 4. PANGGIL CALLBACK SETELAH UPDATE ▼▼▼
        });

        // Listener untuk tombol kurang
        holder.decreaseButton.setOnClickListener(v -> {
            int quantity = currentItem.getQuantity();
            if (quantity > 1) {
                quantity--;
                currentItem.setQuantity(quantity);
                notifyItemChanged(position);
            } else {
                // Hapus item jika kuantitas jadi 0
                cartItemList.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, cartItemList.size());
                Toast.makeText(context, product.getName() + " dihapus", Toast.LENGTH_SHORT).show();
            }
            listener.onCartUpdated(); // ▼▼▼ 5. PANGGIL CALLBACK SETELAH UPDATE ▼▼▼
        });
    }

    @Override
    public int getItemCount() {
        return cartItemList != null ? cartItemList.size() : 0;
    }
}

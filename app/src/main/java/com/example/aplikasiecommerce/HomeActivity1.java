package com.example.aplikasiecommerce;

import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity1 extends AppCompatActivity {

    // 1. Deklarasi variabel di Java
    private EditText searchBar;
    private ImageView cartIcon;
    private ViewPager2 bannerViewPager;
    private RecyclerView categoriesRecyclerView;
    private RecyclerView productRecyclerView;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 2. Hubungkan view dengan variabel menggunakan findViewById
        searchBar = findViewById(R.id.search_bar);
        cartIcon = findViewById(R.id.iv_cart_icon);
        bannerViewPager = findViewById(R.id.banner_viewpager);
        categoriesRecyclerView = findViewById(R.id.categories_recyclerview);
        productRecyclerView = findViewById(R.id.product_recyclerview);

        // 3. Panggil semua fungsi setup
        setupListeners();
        setupBanner();
        setupCategories();
        setupProducts();

        // Mengatur padding untuk system bars (sama seperti di Kotlin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            int left = insets.getInsets(WindowInsetsCompat.Type.systemBars()).left;
            int top = insets.getInsets(WindowInsetsCompat.Type.systemBars()).top;
            int right = insets.getInsets(WindowInsetsCompat.Type.systemBars()).right;
            int bottom = insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
            v.setPadding(left, top, right, bottom);
            return insets;
        });
    }

    // 4. Implementasi fungsi setup dalam Java
    private void setupListeners() {
        // Listener untuk ikon keranjang
        cartIcon.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity1.this, CartActivity.class);
            startActivity(intent);
        });

        // Listener untuk search bar
        searchBar.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String query = searchBar.getText().toString();
                if (!query.isEmpty()) {
                    // Tampilkan Toast dengan query pencarian
                    Toast.makeText(this, "Mencari: " + query, Toast.LENGTH_SHORT).show();
                    // TODO: Implementasikan logika pencarian di sini nanti
                }
                return true; // Mengindikasikan event telah ditangani
            }
            return false; // Mengindikasikan event belum ditangani
        });
    }

    private void setupBanner() {
        // Membuat list di Java menggunakan ArrayList
        List<Integer> bannerImages = new ArrayList<>();
        bannerImages.add(R.drawable.promo3);
        bannerImages.add(R.drawable.promo2);
        bannerImages.add(R.drawable.promo1);

        BannerAdapter1 bannerAdapter = new BannerAdapter1(bannerImages);
        bannerViewPager.setAdapter(bannerAdapter);
    }

    private void setupCategories() {
        List<Category1> categoryList = new ArrayList<>();
        categoryList.add(new Category1("Fashion", R.drawable.categories2));
        categoryList.add(new Category1("Home",  R.drawable.categories1));
        categoryList.add(new Category1("Electronics",  R.drawable.categories5));
        categoryList.add(new Category1("Sports",  R.drawable.categories4));
        categoryList.add(new Category1("Books",  R.drawable.categories3));

        CategoryAdapter1 categoryAdapter = new CategoryAdapter1(categoryList);
        categoriesRecyclerView.setAdapter(categoryAdapter);
    }

    private void setupProducts() {
        List<Product1> productList = new ArrayList<>();
        productList.add(new Product1(
                "TREA Home",
                "Natura Premium Kitchenware Set",
                "Rp. 80.000",
                R.drawable.natura,
                "Satu set peralatan dapur premium yang terbuat dari kayu alami dan silikon tahan panas. Aman untuk panci anti lengket dan nyaman digenggam."
        ));
        productList.add(new Product1(
                "TREA Home",
                "TerraCook Nonstick Cookware Set",
                "Rp. 420.000",
                R.drawable.terracook,
                "Set panci serbaguna dengan lapisan anti lengket keramik yang sehat dan bebas PFOA. Memasak jadi lebih mudah dan menyenangkan."
        ));
        productList.add(new Product1(
                "TREA Fashion",
                "Vintage Layered Set",
                "Rp. 149.000",
                R.drawable.vintage,
                "Set pakaian wanita dengan gaya vintage yang elegan, terdiri dari atasan dan rok. Cocok untuk acara santai maupun formal."
        ));
        productList.add(new Product1(
                "TREA Fashion",
                "Vintage Ribbon Blouse & Button Midi Skirt Set",
                "Rp. 139.000",
                R.drawable.vintageribbon,
                "Tampil menawan dengan set blus berpita dan rok midi berkancing. Memberikan kesan klasik namun tetap modis."
        ));
        productList.add(new Product1(
                "TREA Electronic",
                "Keyboard Retro Bluetooth + Stand  Tablet",
                "Rp. 450.000",
                R.drawable.retro,
                "Keyboard bluetooth retro dengan keycaps bulat dan holder tablet. Desain aesthetic, responsif, kompatibel iOS/Android/Windows. Cocok untuk belajar, kerjdan setup meja lucu."
        ));
        productList.add(new Product1(
                "TREA Sport",
                "Mini Hoop Set Classic Indoor Edition",
                "Rp. 350.000",
                R.drawable.minihoop,
                "Ring basket mini dengan warna modern, kokoh dan mudah dipasang. Cocok untuk latihan santai atau hiburan di dalam ruangan"
        ));
        productList.add(new Product1(
                "TREA Electronic",
                "Duo Wireless Karaoke Set",
                "Rp. 349.000",
                R.drawable.karaoke,
                "Set karaoke portable dengan 2 mic wireless, speaker retro 5W, dan kontrol musik lengkap. Koneksi stabil, suara jernih, dan desain cream–gold elegan untuk penggunaan rumahan maupun konten."
        ));
        productList.add(new Product1(
                "TREA Electronic",
                "Fujifilm Intax Wide 300 White",
                "Rp. 1.950.000",
                R.drawable.fujifilm,
                " Kamera instan Fujifilm Instax Wide 300 dengan film Instax Wide, lensa 95mm, flash otomatis, dan grip ergonomis untuk hasil foto ukuran besar yang lebih jelas. Ideal untuk acara dan foto grup."
        ));
        ProductAdapter1 productAdapter = new ProductAdapter1(productList);
        productRecyclerView.setAdapter(productAdapter);
    }
}

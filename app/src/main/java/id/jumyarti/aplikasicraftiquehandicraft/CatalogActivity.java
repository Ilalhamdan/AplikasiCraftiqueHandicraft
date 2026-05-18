package id.jumyarti.aplikasicraftiquehandicraft;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast; // Tambahan untuk debug

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class CatalogActivity extends AppCompatActivity {

    private LinearLayout btnHome, btnCari, btnLove, btnLokasi, btnCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // PASTIKAN: layout ini memiliki fragmentContainer dan semua ID tombol
        setContentView(R.layout.activity_catalog);

        // Inisialisasi View
        btnHome = findViewById(R.id.btnHome);
        btnCari = findViewById(R.id.btnCari);
        btnLove = findViewById(R.id.btnLove);
        btnLokasi = findViewById(R.id.btnLokasi);
        btnCart = findViewById(R.id.btnCart);

        // Validasi: Jika ada salah satu yang null, aplikasi tidak akan crash saat klik
        if (btnHome == null || btnCari == null || btnLove == null || btnLokasi == null || btnCart == null) {
            Toast.makeText(this, "Error: Beberapa komponen UI tidak ditemukan di layout!", Toast.LENGTH_LONG).show();
            return;
        }

        // Tampilkan HomeFragment sebagai halaman awal
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        // Set Listener
        btnHome.setOnClickListener(v -> loadFragment(new HomeFragment()));
        btnCari.setOnClickListener(v -> loadFragment(new SearchFragment()));
        btnLove.setOnClickListener(v -> loadFragment(new LoveFragment()));
        btnLokasi.setOnClickListener(v -> loadFragment(new LocationFragment()));
        btnCart.setOnClickListener(v -> loadFragment(new CartFragment()));
    }

    public void openSearchFragment() {
        loadFragment(new SearchFragment());
    }

    public void openSearchFragmentWithCategory(String kategori) {
        SearchFragment searchFragment = new SearchFragment();

        Bundle bundle = new Bundle();
        bundle.putString("kategori", kategori);

        searchFragment.setArguments(bundle);

        loadFragment(searchFragment);
    }


    private void loadFragment(Fragment fragment) {
        if (findViewById(R.id.fragmentContainer) != null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .commit();
        } else {
            Toast.makeText(this, "Error: fragmentContainer tidak ditemukan!", Toast.LENGTH_SHORT).show();
        }
    }
}
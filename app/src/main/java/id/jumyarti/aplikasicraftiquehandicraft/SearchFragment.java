package id.jumyarti.aplikasicraftiquehandicraft;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.appcompat.widget.SearchView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import android.app.AlertDialog;
import android.widget.HorizontalScrollView;
import android.widget.FrameLayout;

import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.CornerFamily;
import com.google.android.material.shape.ShapeAppearanceModel;

import androidx.cardview.widget.CardView;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.Collections;

public class SearchFragment extends Fragment {

    private TabLayout tabFilter;
    private SearchView searchView;
    private LinearLayout catBuket, catGanci, catPajangan, catAkses;

    private View cardBuket1, cardGanci1, cardPajangan1, cardAkses1;

    private ImageView btnLoveB1, btnAddB1, btnLoveG1, btnAddG1,
            btnLoveP1, btnAddP1, btnLoveA1, btnAddA1, btnLoveGift1, btnAddGift1;

    // Produk manual lama
    private View gridProdukManual;

    // Section filter baru
    private LinearLayout sectionFilterProduk;
    private GridLayout gridFilterProduk;
    private TextView txtJudulFilterProduk;

    // Section kategori tambahan lama, tetap dipertahankan
    private LinearLayout sectionKategoriProduk;
    private View gridBuket, gridGanci, gridPajangan, gridAkses;
    private TextView txtJudulKategoriProduk;

    private FavoriteViewModel favoriteViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_search, container, false);

        favoriteViewModel = new ViewModelProvider(requireActivity()).get(FavoriteViewModel.class);


        searchView = view.findViewById(R.id.searchView);
        tabFilter = view.findViewById(R.id.tabFilter);

        // Card produk lama
        gridProdukManual = view.findViewById(R.id.gridProdukManual);

        cardBuket1 = view.findViewById(R.id.cardProdBuket1);
        cardGanci1 = view.findViewById(R.id.cardProdGanci1);
        cardPajangan1 = view.findViewById(R.id.cardProdPajangan1);
        cardAkses1 = view.findViewById(R.id.cardProdAkses1);


        // Section filter baru
        sectionFilterProduk = view.findViewById(R.id.sectionFilterProduk);
        gridFilterProduk = view.findViewById(R.id.gridFilterProduk);
        txtJudulFilterProduk = view.findViewById(R.id.txtJudulFilterProduk);

        // Section kategori lama, tetap aman
        sectionKategoriProduk = view.findViewById(R.id.sectionKategoriProduk);
        txtJudulKategoriProduk = view.findViewById(R.id.txtJudulKategoriProduk);

        gridBuket = view.findViewById(R.id.gridBuket);
        gridGanci = view.findViewById(R.id.gridGanci);
        gridPajangan = view.findViewById(R.id.gridPajangan);
        gridAkses = view.findViewById(R.id.gridAkses);

        initKategori(view);
        initProdukManual(view);
        setupTabListener();
        setupSearchView();

// Cek apakah SearchFragment dibuka dari icon kategori di Home
        String kategoriDariHome = null;

        if (getArguments() != null) {
            kategoriDariHome = getArguments().getString("kategori");
        }

        if (kategoriDariHome != null && !kategoriDariHome.isEmpty()) {
            tampilkanProdukKategori(kategoriDariHome);
        } else {
            // Saat halaman Cari dibuka biasa, langsung tampilkan semua produk
            tampilkanAll();
        }

        return view;
    }

    private void initKategori(View view) {
        catBuket = view.findViewById(R.id.catBuket);
        catGanci = view.findViewById(R.id.catGanci);
        catPajangan = view.findViewById(R.id.catPajangan);
        catAkses = view.findViewById(R.id.catAkses);


        catBuket.setOnClickListener(v -> tampilkanProdukKategori("Buket"));
        catGanci.setOnClickListener(v -> tampilkanProdukKategori("Ganci"));
        catPajangan.setOnClickListener(v -> tampilkanProdukKategori("Pajangan"));
        catAkses.setOnClickListener(v -> tampilkanProdukKategori("Aksesoris"));

    }

    private void initProdukManual(View view) {
        btnLoveB1 = view.findViewById(R.id.btnLoveBuket1);
        btnAddB1 = view.findViewById(R.id.btnAddBuket1);
        setupButtonAction(btnLoveB1, btnAddB1, "Buket Biru", "Rp 150.000", R.drawable.aa);

        btnLoveG1 = view.findViewById(R.id.btnLoveGanci1);
        btnAddG1 = view.findViewById(R.id.btnAddGanci1);
        setupButtonAction(btnLoveG1, btnAddG1, "Buket Pink", "Rp 135.000", R.drawable.bb);

        btnLoveP1 = view.findViewById(R.id.btnLovePajangan1);
        btnAddP1 = view.findViewById(R.id.btnAddPajangan1);
        setupButtonAction(btnLoveP1, btnAddP1, "Ganci Rajut", "Rp 35.000", R.drawable.gbr1);

        btnLoveA1 = view.findViewById(R.id.btnLoveAkses1);
        btnAddA1 = view.findViewById(R.id.btnAddAkses1);
        setupButtonAction(btnLoveA1, btnAddA1, "Ganci", "Rp 20.000", R.drawable.gbr2);

        btnLoveGift1 = view.findViewById(R.id.btnLoveGift1);
        btnAddGift1 = view.findViewById(R.id.btnAddGift1);
        setupButtonAction(btnLoveGift1, btnAddGift1, "Tas Rajut Cream", "Rp 120.000", R.drawable.ktg1);    }

    private void setupButtonAction(ImageView btnLove, ImageView btnAdd, String name, String harga, int gambar) {
        if (btnLove != null) {

            if (favoriteViewModel.isFavorite(name)) {
                btnLove.setImageResource(R.drawable.ic_heart_filled);
                btnLove.setTag("filled");
            } else {
                btnLove.setImageResource(R.drawable.ic_heart_outline);
                btnLove.setTag("outline");
            }

            btnLove.setOnClickListener(v -> toggleLove(btnLove, name, harga, gambar));
        }

        if (btnAdd != null) {
            btnAdd.setOnClickListener(v -> {
                CartViewModel viewModel = new ViewModelProvider(requireActivity()).get(CartViewModel.class);

                Produk p = new Produk(
                        name,
                        "Produk Handmade",
                        ubahHargaKeAngka(harga),
                        gambar
                );

                viewModel.addToCart(p);

                Toast.makeText(getContext(), name + " masuk keranjang!", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void setupSearchView() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                cariProduk(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                cariProduk(newText);
                return true;
            }
        });
    }


    private void setupTabListener() {
        tabFilter.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                String status = tab.getText().toString();

                searchView.setQuery("", false);
                searchView.clearFocus();

                if (status.equalsIgnoreCase("All")) {
                    tampilkanAll();
                } else if (status.equalsIgnoreCase("Populer")) {
                    tampilkanPopuler();
                } else if (status.equalsIgnoreCase("Terbaru")) {
                    tampilkanTerbaru();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    // =========================
    // DATA PRODUK UTAMA
    // =========================
    private ArrayList<ProdukItem> getSemuaProduk() {
        ArrayList<ProdukItem> list = new ArrayList<>();

        // BUKET
        list.add(new ProdukItem("Buket Daisy", "Rp 150.000", R.drawable.aa, "Buket", true));
        list.add(new ProdukItem("Buket Mawar", "Rp 135.000", R.drawable.bb, "Buket", true));
        list.add(new ProdukItem("Buket Lily", "Rp 155.000", R.drawable.cc, "Buket", true));
        list.add(new ProdukItem("Buket Bunga Matahari", "Rp 137.000", R.drawable.dd, "Buket", true));
        list.add(new ProdukItem("Buket Lavender", "Rp 167.000", R.drawable.ee, "Buket", true));

        // GANCI
        list.add(new ProdukItem("Ganci Cermin", "Rp 17.000", R.drawable.gbr3, "Ganci", true));
        list.add(new ProdukItem("Ganci Custom", "Rp 20.000", R.drawable.gbr2, "Ganci", true));
        list.add(new ProdukItem("Ganci Seventeen", "Rp 45.000", R.drawable.produk1, "Ganci", true));
        list.add(new ProdukItem("Ganci Ghost Charm", "Rp 15.000", R.drawable.gbr4, "Ganci", true));
        list.add(new ProdukItem("Ganci Ring", "Rp 10.000", R.drawable.gbr5, "Ganci", true));


        // PAJANGAN
        list.add(new ProdukItem("Boneka Koala", "Rp 55.000", R.drawable.produk2, "Pajangan", true));
        list.add(new ProdukItem("Boneka Bebek", "Rp 60.000", R.drawable.produk3, "Pajangan", false));
        list.add(new ProdukItem("Sovenir", "Rp 160.000", R.drawable.produk4, "Pajangan", false));
        list.add(new ProdukItem("Tatakan Meja", "Rp 60.000", R.drawable.produk5, "Pajangan", false));
        list.add(new ProdukItem("Tas Botol", "Rp 73.000", R.drawable.produk6, "Pajangan", false));

        // AKSESORIS
        list.add(new ProdukItem("Tas Crem", "Rp 125.000", R.drawable.ktg1, "Aksesoris", true));
        list.add(new ProdukItem("Tas Selempang", "Rp 110.000", R.drawable.ktg2, "Aksesoris", true));
        list.add(new ProdukItem("Tas Pouch", "Rp 135.000", R.drawable.ktg3, "Aksesoris", false));
        list.add(new ProdukItem("Jepitan Gerbera", "Rp 15.000", R.drawable.ktg4, "Aksesoris", false));
        list.add(new ProdukItem("Jepitan Topi", "Rp 15.000", R.drawable.ktg5, "Aksesoris", false));



        // NANTI KALAU ADA PRODUK BARU, TAMBAHKAN DI PALING BAWAH
        // Terbaru otomatis ambil 10 produk terakhir dari list ini.

        return list;
    }

    private void cariProduk(String keyword) {
        String query = keyword.toLowerCase().trim();

        if (query.isEmpty()) {
            tampilkanAll();
            return;
        }

        ArrayList<ProdukItem> semuaProduk = getSemuaProduk();
        ArrayList<ProdukItem> hasilCari = new ArrayList<>();

        for (ProdukItem produk : semuaProduk) {
            if (produk.nama.toLowerCase().contains(query)
                    || produk.kategori.toLowerCase().contains(query)
                    || produk.harga.toLowerCase().contains(query)) {

                hasilCari.add(produk);
            }
        }

        tampilkanModeFilter("Hasil Pencarian: " + keyword, hasilCari);
    }

    // =========================
    // LOGIKA TAB
    // =========================
    private void tampilkanAll() {
        ArrayList<ProdukItem> list = getSemuaProduk();

        Collections.shuffle(list);

        tampilkanModeFilter("Semua Produk", list);
    }

    private void tampilkanPopuler() {
        ArrayList<ProdukItem> semua = getSemuaProduk();
        ArrayList<ProdukItem> populer = new ArrayList<>();

        populer.addAll(ambilPopulerPerKategori(semua, "Buket", 2));
        populer.addAll(ambilPopulerPerKategori(semua, "Ganci", 2));
        populer.addAll(ambilPopulerPerKategori(semua, "Pajangan", 2));
        populer.addAll(ambilPopulerPerKategori(semua, "Aksesoris", 2));
        populer.addAll(ambilPopulerPerKategori(semua, "Gift", 2));

        tampilkanModeFilter("Produk Populer", populer);
    }

    private ArrayList<ProdukItem> ambilPopulerPerKategori(ArrayList<ProdukItem> semua, String kategori, int batas) {
        ArrayList<ProdukItem> hasil = new ArrayList<>();

        for (ProdukItem p : semua) {
            if (p.kategori.equalsIgnoreCase(kategori) && p.isPopuler) {
                hasil.add(p);
            }

            if (hasil.size() == batas) {
                break;
            }
        }

        return hasil;
    }

    private void tampilkanTerbaru() {
        ArrayList<ProdukItem> semua = getSemuaProduk();
        ArrayList<ProdukItem> terbaru = new ArrayList<>();

        int total = semua.size();
        int mulaiDari = Math.max(total - 10, 0);

        for (int i = total - 1; i >= mulaiDari; i--) {
            terbaru.add(semua.get(i));
        }

        tampilkanModeFilter("Produk Terbaru", terbaru);
    }

    private void tampilkanProdukKategori(String kategori) {
        searchView.setQuery("", false);
        searchView.clearFocus();

        ArrayList<ProdukItem> semua = getSemuaProduk();
        ArrayList<ProdukItem> hasil = new ArrayList<>();

        for (ProdukItem p : semua) {
            if (p.kategori.equalsIgnoreCase(kategori)) {
                hasil.add(p);
            }
        }

        tampilkanModeFilter("Produk " + kategori, hasil);
    }

    // =========================
    // TAMPILAN PRODUK
    // =========================
    private void tampilkanProdukManual() {
        if (gridProdukManual != null) {
            gridProdukManual.setVisibility(View.VISIBLE);
        }

        if (sectionFilterProduk != null) {
            sectionFilterProduk.setVisibility(View.GONE);
        }

        sembunyikanSectionKategoriTambahan();
    }

    private void tampilkanModeFilter(String judul, ArrayList<ProdukItem> list) {
        if (gridProdukManual != null) {
            gridProdukManual.setVisibility(View.GONE);
        }

        if (sectionKategoriProduk != null) {
            sectionKategoriProduk.setVisibility(View.GONE);
        }

        if (sectionFilterProduk != null) {
            sectionFilterProduk.setVisibility(View.VISIBLE);
        }

        if (txtJudulFilterProduk != null) {
            txtJudulFilterProduk.setText(judul);
        }

        if (gridFilterProduk != null) {
            gridFilterProduk.removeAllViews();

            if (list.isEmpty()) {
                TextView kosong = new TextView(getContext());
                kosong.setText("Produk belum tersedia");
                kosong.setTextSize(14);
                kosong.setTextColor(android.graphics.Color.parseColor("#6B4A45"));
                kosong.setPadding(0, dpToPx(12), 0, dpToPx(12));
                gridFilterProduk.addView(kosong);
                return;
            }

            for (ProdukItem produk : list) {
                gridFilterProduk.addView(buatCardProduk(produk));
            }
        }
    }

    private View buatCardProduk(ProdukItem produk) {
        CardView cardView = new CardView(requireContext());

        cardView.setCardBackgroundColor(android.graphics.Color.parseColor("#B07A87"));

        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = 0;
        params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        params.setMargins(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8));

        cardView.setLayoutParams(params);
        cardView.setRadius(dpToPx(16));
        cardView.setCardElevation(dpToPx(4));
        cardView.setUseCompatPadding(true);

        RelativeLayout wrapper = new RelativeLayout(requireContext());
        wrapper.setPadding(dpToPx(12), dpToPx(12), dpToPx(12), dpToPx(12));

        ImageView btnLove = new ImageView(requireContext());
        btnLove.setId(View.generateViewId());

        if (favoriteViewModel.isFavorite(produk.nama)) {
            btnLove.setImageResource(R.drawable.ic_heart_filled);
            btnLove.setTag("filled");
        } else {
            btnLove.setImageResource(R.drawable.ic_heart_outline);
            btnLove.setTag("outline");
        }

        btnLove.setColorFilter(android.graphics.Color.parseColor("#8F4C5A"));

        RelativeLayout.LayoutParams loveParams =
                new RelativeLayout.LayoutParams(dpToPx(24), dpToPx(24));
        loveParams.addRule(RelativeLayout.ALIGN_PARENT_END);
        btnLove.setLayoutParams(loveParams);

        ImageView imgProduk = new ImageView(requireContext());
        imgProduk.setId(View.generateViewId());
        imgProduk.setImageResource(produk.gambar);
        imgProduk.setScaleType(ImageView.ScaleType.CENTER_CROP);

// klik gambar untuk buka popup detail produk
        imgProduk.setOnClickListener(v -> tampilkanDetailProduk(produk));

        RelativeLayout.LayoutParams imgParams =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dpToPx(105));
        imgParams.addRule(RelativeLayout.BELOW, btnLove.getId());
        imgParams.setMargins(0, dpToPx(8), 0, 0);
        imgProduk.setLayoutParams(imgParams);

        TextView txtNama = new TextView(requireContext());
        txtNama.setId(View.generateViewId());
        txtNama.setText(produk.nama);
        txtNama.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        txtNama.setTextSize(12);
        txtNama.setTypeface(null, android.graphics.Typeface.BOLD);
        txtNama.setMaxLines(1);

        RelativeLayout.LayoutParams namaParams =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
        namaParams.addRule(RelativeLayout.BELOW, imgProduk.getId());
        namaParams.setMargins(0, dpToPx(8), 0, 0);
        txtNama.setLayoutParams(namaParams);

        TextView txtHarga = new TextView(requireContext());
        txtHarga.setText(produk.harga);
        txtHarga.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        txtHarga.setTextSize(12);

        RelativeLayout.LayoutParams hargaParams =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
        hargaParams.addRule(RelativeLayout.BELOW, txtNama.getId());
        txtHarga.setLayoutParams(hargaParams);

        ImageView btnAdd = new ImageView(requireContext());
        btnAdd.setImageResource(R.drawable.ic_add_24);
        btnAdd.setColorFilter(android.graphics.Color.parseColor("#F3E8D6"));
        btnAdd.setBackgroundResource(R.drawable.bg_category);
        btnAdd.setPadding(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8));

        RelativeLayout.LayoutParams addParams =
                new RelativeLayout.LayoutParams(dpToPx(32), dpToPx(32));
        addParams.addRule(RelativeLayout.ALIGN_PARENT_END);
        addParams.addRule(RelativeLayout.BELOW, txtNama.getId());
        btnAdd.setLayoutParams(addParams);

        btnLove.setOnClickListener(v -> toggleLove(btnLove, produk.nama, produk.harga, produk.gambar));

        btnAdd.setOnClickListener(v -> {
            CartViewModel viewModel = new ViewModelProvider(requireActivity()).get(CartViewModel.class);

            int hargaAngka = ubahHargaKeAngka(produk.harga);

            Produk p = new Produk(
                    produk.nama,
                    produk.kategori,
                    hargaAngka,
                    produk.gambar
            );

            viewModel.addToCart(p);

            Toast.makeText(getContext(), produk.nama + " masuk keranjang!", Toast.LENGTH_SHORT).show();
        });

        wrapper.addView(btnLove);
        wrapper.addView(imgProduk);
        wrapper.addView(txtNama);
        wrapper.addView(txtHarga);
        wrapper.addView(btnAdd);

        cardView.addView(wrapper);

        return cardView;
    }

    private void tampilkanDetailProduk(ProdukItem produk) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());

        LinearLayout container = new LinearLayout(requireContext());
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));
        container.setBackgroundColor(android.graphics.Color.parseColor("#F3E8D6"));

        // GAMBAR UTAMA
        ImageView imgUtama = new ImageView(requireContext());
        imgUtama.setImageResource(produk.gambar);
        imgUtama.setScaleType(ImageView.ScaleType.CENTER_CROP);

        LinearLayout.LayoutParams imgUtamaParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dpToPx(210)
        );
        imgUtama.setLayoutParams(imgUtamaParams);

        // DESKRIPSI
        TextView txtDeskripsi = new TextView(requireContext());
        txtDeskripsi.setText(getDeskripsiProduk(produk));
        txtDeskripsi.setTextColor(android.graphics.Color.parseColor("#4A2E2A"));
        txtDeskripsi.setTextSize(13);
        txtDeskripsi.setLineSpacing(dpToPx(4), 1.0f);
        txtDeskripsi.setPadding(0, dpToPx(12), 0, dpToPx(12));

        // THUMBNAIL GAMBAR KECIL
        HorizontalScrollView scrollThumb = new HorizontalScrollView(requireContext());
        scrollThumb.setHorizontalScrollBarEnabled(false);

        LinearLayout rowThumb = new LinearLayout(requireContext());
        rowThumb.setOrientation(LinearLayout.HORIZONTAL);
        rowThumb.setGravity(android.view.Gravity.CENTER_VERTICAL);

        int[] gambarDetail = getGambarDetailProduk(produk);

        for (int gambar : gambarDetail) {
            FrameLayout thumbBox = new FrameLayout(requireContext());
            thumbBox.setBackgroundResource(R.drawable.bg_category);
            thumbBox.setPadding(dpToPx(4), dpToPx(4), dpToPx(4), dpToPx(4));

            LinearLayout.LayoutParams boxParams = new LinearLayout.LayoutParams(
                    dpToPx(82),
                    dpToPx(82)
            );
            boxParams.setMargins(0, 0, dpToPx(10), 0);
            thumbBox.setLayoutParams(boxParams);

            ShapeableImageView thumb = new ShapeableImageView(requireContext());
            thumb.setImageResource(gambar);
            thumb.setScaleType(ImageView.ScaleType.CENTER_CROP);

            thumb.setShapeAppearanceModel(
                    new ShapeAppearanceModel()
                            .toBuilder()
                            .setAllCorners(CornerFamily.ROUNDED, dpToPx(12))
                            .build()
            );

            FrameLayout.LayoutParams imgThumbParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            );
            thumb.setLayoutParams(imgThumbParams);

            thumbBox.setOnClickListener(v -> imgUtama.setImageResource(gambar));

            thumbBox.addView(thumb);
            rowThumb.addView(thumbBox);
        }

        scrollThumb.addView(rowThumb);

        container.addView(imgUtama);
        container.addView(txtDeskripsi);
        container.addView(scrollThumb);

        AlertDialog dialog = builder.setView(container).create();

        // Klik area luar popup untuk menutup
        dialog.setCanceledOnTouchOutside(true);

        dialog.show();
    }

    private String getDeskripsiProduk(ProdukItem produk) {

        // BUKET
        if (produk.nama.equalsIgnoreCase("Buket Daisy")) {
            return "Buket Daisy handmade dengan tampilan manis dan lembut, cocok untuk hadiah ulang tahun, wisuda, atau kejutan spesial.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi buket keseluruhan: ± 35–40 cm\n" +
                    "Lebar buket keseluruhan: ± 25–30 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade dan proses wrapping)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Kawat khusus bunga (batang fleksibel & kokoh)\n" +
                    "Kertas wrapping premium (spunbond & cellophane)\n" +
                    "Pita satin premium\n" +
                    "\n" +
                    "Warna:\n" +
                    "Biru tua & biru muda (bunga mawar & bunga kecil)\n" +
                    "Putih (bunga daisy & selingan bunga kecil)\n" +
                    "Kuning (tengah bunga daisy & bunga kecil)\n" +
                    "Hijau muda & hijau tua (daun & batang)\n" +
                    "Biru cerah & putih (warna kertas wrapping & pita)\n" ;

        } else if (produk.nama.equalsIgnoreCase("Buket Mawar")) {
            return "Buket Mawar handmade dengan nuansa romantis, cocok untuk hadiah pasangan, sahabat, atau acara istimewa.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi buket keseluruhan: ± 40–45 cm\n" +
                    "Lebar buket keseluruhan: ± 35–40 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade dan proses wrapping)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Kawat khusus bunga (batang fleksibel & kokoh)\n" +
                    "Kertas wrapping premium (spunbond & tissue paper jaring)\n" +
                    "Pita satin premium\n" +
                    "\n" +
                    "Warna:\n" +
                    "Merah muda / pink mamba (bunga mawar besar & bunga kecil)\n" +
                    "Putih bersih (selingan bunga kecil)\n" +
                    "Kuning (tengah bunga kecil)\n" +
                    "Hijau tua & hijau pucat (daun & batang rajut)\n" +
                    "Soft pink / merah muda lembut (warna kertas wrapping & pita)";
        } else if (produk.nama.equalsIgnoreCase("Buket Lily")) {
            return "Buket Lily handmade dengan desain elegan dan cantik, cocok untuk hadiah formal maupun dekorasi.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi buket keseluruhan: ± 35–40 cm\n" +
                    "Lebar buket keseluruhan: ± 30–35 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade dan proses wrapping)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Kawat khusus bunga (batang fleksibel & penopang kelopak)\n" +
                    "Kertas wrapping premium jenis goni/jaring estetik & kain rajut hitam\n" +
                    "Pita rajut senada\n" +
                    "\n" +
                    "Warna:\n" +
                    "Biru muda bunga lili utama & kuncup tulip\n" +
                    "Hijau tua daun utama\n" +
                    "Putih bersih putik bunga & selingan bunga kecil\n" +
                    "Merah muda & merah maroon bunga kecil\n" +
                    "Hitam & cream gading kertas wrapping jaring\n" +
                    "Biru muda pita rajut";
        } else if (produk.nama.equalsIgnoreCase("Buket Bunga Matahari")) {
            return "Buket Bunga Matahari handmade dengan warna cerah, cocok untuk hadiah yang memberi kesan hangat dan ceria.\n" +
                    "Ukuran:\n" +
                    "Tinggi buket keseluruhan: ± 40–45 cm\n" +
                    "Lebar buket keseluruhan: ± 30–35 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade dan proses wrapping)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Kawat khusus bunga (batang fleksibel & penopang kelopak)\n" +
                    "Kain rajut premium untuk wrapping\n" +
                    "Pita rajut tebal bertekstur\n" +
                    "\n" +
                    "Warna:\n" +
                    "Kuning cerah (kelopak bunga matahari)\n" +
                    "Coklat tua (tengah bunga matahari)\n" +
                    "Hijau segar (daun rajut & kuncup bunga)\n" +
                    "Kuning muda & cream (selingan bunga kecil pelengkap)\n" +
                    "Moka / coklat muda hangat (warna utama kain wrapping)\n" +
                    "Khaki / emas redup (warna pita rajut)\n" +
                    "Aksen tambahan: hitam (label dekoratif di bagian atas)";
        } else if (produk.nama.equalsIgnoreCase("Buket Lavender")) {
            return "Buket Lavender handmade dengan nuansa lembut dan aesthetic, cocok untuk hadiah atau dekorasi ruangan.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi buket keseluruhan: ± 40–45 cm\n" +
                    "Lebar buket keseluruhan: ± 35–40 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade dan proses wrapping)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Kawat khusus bunga (batang fleksibel & penopang kelopak)\n" +
                    "Kertas wrapping premium (spunbond tebal & tissue jaring)\n" +
                    "Pita satin premium\n" +
                    "\n" +
                    "Warna:\n" +
                    "Ungu tua & ungu muda (bunga mawar, hydrangea, & lavender)\n" +
                    "Putih bersih (bunga lili utama)\n" +
                    "Hijau tua (daun eucalyptus & dedaunan pelengkap)\n" +
                    "Ungu gelap (warna kertas wrapping & jaring)\n" +
                    "Putih (warna pita satin)";

            // GANCI
        } else if (produk.nama.equalsIgnoreCase("Ganci Cermin")) {
            return "Ganci Cermin handmade yang lucu dan unik, cocok untuk gantungan kunci, tas, atau hadiah kecil.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Diameter cermin: ± 6–7 cm\n" +
                    "Diameter keseluruhan (termasuk bulu): ± 9–10 cm\n" +
                    "Panjang tali gantungan lada: ± 10–12 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena proses handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Kawat bulu premium (pipe cleaner chenille)\n" +
                    "Cermin kaca mini (akrilik/kaca tebal aman)\n" +
                    "Gantungan kunci tali lada plastik (ball chain)\n" +
                    "Mutiara imitasi (faux pearl) untuk dekorasi tengah bunga\n" +
                    "\n" +
                    "Warna:\n" +
                    "Biru muda / sky blue (warna bingkai luar & bunga bawah)\n" +
                    "Merah muda / soft pink (warna bingkai dalam, bunga atas, & tali gantungan)\n" +
                    "Putih mutiara (aksen tengah bunga)";
        } else if (produk.nama.equalsIgnoreCase("Ganci Custom")) {
            return "Ganci Custom handmade dengan desain unik, cocok untuk aksesoris pribadi atau hadiah custom.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi boneka: ± 8–10 cm\n" +
                    "Lebar boneka: ± 4–5 cm\n" +
                    "Diameter ring gantungan: ± 2.5 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Isian dalam dakron super (silikon berkualitas)\n" +
                    "Gantungan kunci besi tebal & kokoh dengan tali gantungan warna-warni\n" +
                    "\n" +
                    "Warna:\n" +
                    "Kuning & coklat tua (karakter utama Spongebob)\n" +
                    "Merah bintik putih, putih, & hijau (karakter jamur merah)\n" +
                    "Ungu bintik putih, putih, & hijau (karakter jamur ungu)\n" +
                    "Aksen tambahan: merah (dasi Spongebob), putih & hitam (detail mata serta mulut)";
        } else if (produk.nama.equalsIgnoreCase("Ganci Seventeen")) {
            return "Ganci Seventeen handmade dengan tampilan lucu dan menarik, cocok untuk koleksi atau aksesoris tas.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi boneka: ± 9–10 cm\n" +
                    "Lebar boneka: ± 6–7 cm\n" +
                    "Tebal (lebar samping): ± 4–5 cm\n" +
                    "Diameter ring gantungan: ± 2.5–3 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Isian dalam dakron super (silikon berkualitas)\n" +
                    "Gantungan kunci besi tebal & kokoh\n" +
                    "\n" +
                    "Warna:\n" +
                    "Putih bersih (warna utama varian putih)\n" +
                    "Merah muda / pink lembut (pipi & semburat kepala atas)\n" +
                    "Oranye / jingga cerah (warna utama varian jeruk)\n" +
                    "Hijau tua (daun pada varian jeruk)\n" +
                    "Hitam & putih (detail mata & mulut)\n" +
                    "Aksen tambahan: biru elektrik (mini charm bulat pada ring putih)";
        } else if (produk.nama.equalsIgnoreCase("Ganci Ghost Charm")) {
            return "Ganci Ghost Charm handmade berukuran kecil dengan tampilan cantik, cocok untuk hadiah mini atau souvenir.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi boneka utama: ± 7–8 cm\n" +
                    "Lebar boneka utama: ± 6–7 cm\n" +
                    "Panjang tali gantung atas: ± 15–20 cm\n" +
                    "Panjang rumbai dekorasi bawah: ± 10–12 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Isian dalam dakron super (silikon berkualitas)\n" +
                    "Manik mata hitam mini (safety eyes)\n" +
                    "\n" +
                    "Warna:\n" +
                    "Putih bersih (warna dasar tubuh hantu kecil)\n" +
                    "Hitam & kuning cerah (topi karakter kucing)\n" +
                    "Merah muda (topi karakter kuromi/my melody style)\n" +
                    "Hitam, pink, kuning muda, & biru muda (warna dekorasi bunga, bintang, dan rumbai bawah)";
        } else if (produk.nama.equalsIgnoreCase("Ganci Ring")) {
            return "Ganci Ring handmade simpel dan ringan, cocok untuk gantungan kunci sehari-hari.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Diameter lingkaran ganci: ± 7–8 cm\n" +
                    "Tinggi keseluruhan (termasuk bunga & daun): ± 9–10 cm\n" +
                    "Panjang tali gantungan lada: ± 10–12 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena proses handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Kawat bulu premium (pipe cleaner chenille)\n" +
                    "Gantungan kunci tali lada metal (ball chain)\n" +
                    "Mutiara imitasi (faux pearl) berbagai ukuran untuk dekorasi\n" +
                    "\n" +
                    "Warna:\n" +
                    "Coklat tua / dark brown (warna lingkaran utama & kelopak bunga depan)\n" +
                    "Khaki / coklat muda (warna kelopak bunga latar)\n" +
                    "Hijau daun / green (warna dua daun bawah)\n" +
                    "Putih mutiara (aksen biji mutiara pada lingkaran & tengah bunga)\n" +
                    "Gold / emas (warna tali gantungan lada)";

            // PAJANGAN
        } else if (produk.nama.equalsIgnoreCase("Boneka Koala")) {
            return "Boneka Koala handmade yang lucu dan menggemaskan, cocok untuk pajangan meja, kamar, atau hadiah.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi boneka: ± 9–11 cm\n" +
                    "Lebar boneka (termasuk telinga): ± 8–10 cm\n" +
                    "Tebal (lebar samping): ± 5–6 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Isian dalam dakron super (silikon berkualitas)\n" +
                    "Manik mata hitam mengkilap (safety eyes)\n" +
                    "\n" +
                    "Warna:\n" +
                    "Abu-abu muda (warna utama varian abu)\n" +
                    "Coklat tua (warna utama varian coklat)\n" +
                    "Ungu muda / lavender (warna utama varian ungu)\n" +
                    "Putih gading / cream (warna dalam telinga, tangan, & kaki)\n" +
                    "Hitam pekat (detail hidung & rajutan alis)";
        } else if (produk.nama.equalsIgnoreCase("Boneka Bebek")) {
            return "Boneka Bebek handmade dengan bentuk imut, cocok untuk dekorasi kamar atau koleksi pribadi.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi boneka: ± 8–10 cm\n" +
                    "Lebar boneka: ± 6–7 cm\n" +
                    "Tebal (lebar samping): ± 5–6 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Isian dalam dakron super (silikon berkualitas)\n" +
                    "Manik mata hitam mengkilap (safety eyes)\n" +
                    "Gantungan kunci besi (pada varian ganci)\n" +
                    "\n" +
                    "Warna:\n" +
                    "Kuning muda / cream gading (warna tubuh anak ayam topi biru)\n" +
                    "Hijau rumput (warna kupluk rajut & tali ikat)\n" +
                    "Biru muda (warna kupluk rajut & tali ikat)\n" +
                    "Merah muda / soft pink (warna syal rajut & semburat pipi merona)";
        } else if (produk.nama.equalsIgnoreCase("Sovenir")) {
            return "Souvenir handmade dengan tampilan menarik, cocok untuk hadiah acara, kenang-kenangan, atau pajangan.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "kuran:\n" +
                    "Tinggi kotak akrilik: ± 24–28 cm (belum termasuk handle)\n" +
                    "Lebar kotak akrilik: ± 28–32 cm\n" +
                    "Tebal (lebar samping): ± 10–12 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena proses penataan handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Kotak koper display akrilik transparan tebal premium\n" +
                    "Kawat penopang bunga rajut khusus\n" +
                    "Dekorasi rumput (artificial grass style)\n" +
                    "Pita rajut dekoratif\n" +
                    "\n" +
                    "Warna:\n" +
                    "Kuning cerah & coklat tua (bunga matahari utama)\n" +
                    "Putih bunga daisy kecil & tulip putih\n" +
                    "Hijau lumut & hijau tua (rumput, daun, & batang)\n" +
                    "Transparan bening (warna kotak akrilik)\n" +
                    "Putih gading / off-white (warna pita rajut dekoratif)";
        } else if (produk.nama.equalsIgnoreCase("Tatakan Meja")) {
            return "Tatakan Meja handmade yang cantik dan fungsional, cocok untuk mempercantik meja rumah atau kantor.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Diameter tatakan gelas bunga merah: ± 14–16 cm\n" +
                    "Diameter wadah/keranjang coklat: ± 8–10 cm\n" +
                    "Tinggi wadah/keranjang coklat: ± 5–6 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "\n" +
                    "Warna:\n" +
                    "Putih bersih (warna dasar tengah tatakan)\n" +
                    "Merah cerah (kelopak bunga mawar pada tatakan)\n" +
                    "Hijau tua (daun penyambung bunga)\n" +
                    "Coklat muda / coklat kayu (warna utama wadah keranjang)\n" +
                    "Merah muda / soft pink (varian isi bunga mawar pelengkap)";
        } else if (produk.nama.equalsIgnoreCase("Tas Botol")) {
            return "Tas Botol handmade yang praktis dan unik, cocok untuk membawa botol minum dengan tampilan aesthetic.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi wadah botol: ± 20–24 cm\n" +
                    "Lebar/diameter wadah: ± 7–9 cm (fleksibel mengikuti bentuk botol)\n" +
                    "Panjang tali tangan/gantungan atas: ± 15–20 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Manik mata hitam mini (safety eyes)\n" +
                    "Tali rajut serut yang kuat\n" +
                    "\n" +
                    "Warna:\n" +
                    "Kuning lemon / kuning muda cerah (warna utama keseluruhan)\n" +
                    "Hitam & merah (detail manik mata dan senyuman rajut)";

            // AKSESORIS
        } else if (produk.nama.equalsIgnoreCase("Tas Crem")) {
            return "Tas Crem handmade dengan desain simpel dan manis, cocok untuk digunakan sehari-hari.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi tas: ± 22–25 cm\n" +
                    "Lebar tas: ± 18–20 cm\n" +
                    "Tebal (lebar samping): ± 6–8 cm\n" +
                    "Panjang tali tangan (handle atas): ± 25–30 cm\n" +
                    "Panjang tali selempang: ± 100–110 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium)\n" +
                    "Kancing dekoratif rajut & kancing magnet tersembunyi\n" +
                    "Tali rajut selempang yang kuat & fleksibel\n" +
                    "\n" +
                    "Warna:\n" +
                    "Cream / putih gading (warna utama tas & tali selempang)\n" +
                    "Coklat muda hangat (penutup, & garis pinggiran tas)\n" +
                    "Kuning (tengah bunga matahari)\n" +
                    "Coklat tua (kelopak bunga matahari)";
        } else if (produk.nama.equalsIgnoreCase("Tas Selempang")) {
            return "Tas Selempang handmade yang praktis dan stylish, cocok untuk jalan santai atau aktivitas harian.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi tas: ± 20–24 cm\n" +
                    "Lebar tas: ± 14–16 cm\n" +
                    "Tebal (lebar samping): ± 4–6 cm\n" +
                    "Panjang tali tangan (handle atas): ± 15–20 cm\n" +
                    "Panjang tali selempang: ± 100–110 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium tebal)\n" +
                    "Pengait & ring besi untuk tali selempang\n" +
                    "Kancing magnet tersembunyi (pada penutup tas)\n" +
                    "\n" +
                    "Warna:\n" +
                    "Hitam pekat (warna utama tas & tali)\n" +
                    "Kuning cerah (kelopak bunga matahari)\n" +
                    "Coklat tua (tengah bunga matahari)";
        } else if (produk.nama.equalsIgnoreCase("Tas Pouch")) {
            return "Tas Pouch handmade berukuran kecil, cocok untuk menyimpan barang kecil seperti kosmetik atau aksesoris.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Tinggi tas: ± 11–13 cm\n" +
                    "Lebar tas: ± 22–24 cm\n" +
                    "Tebal (lebar samping): ± 10–12 cm\n" +
                    "Panjang tali tangan (handle rajut): ± 25–30 cm\n" +
                    "Panjang tali selempang (leather strap): ± 90–110 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Benang rajut (cotton yarn premium tebal)\n" +
                    "Tali selempang kulit sintetis dengan pengait besi kokoh\n" +
                    "Resleting berkualitas (zipper closure)\n" +
                    "\n" +
                    "Warna:\n" +
                    "Hitam pekat (warna utama tas & tali tangan rajut)\n" +
                    "Merah muda / pink lembut (kelopak bunga)\n" +
                    "Putih bersih (tengah bunga)\n" +
                    "Aksen tambahan: hitam (tali selempang kulit & detail pengait)";
        } else if (produk.nama.equalsIgnoreCase("Jepitan Gerbera")) {
            return "Jepitan Gerbera handmade dengan tampilan bunga cantik, cocok untuk mempermanis gaya rambut.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Diameter bunga: ± 6–7 cm\n" +
                    "Panjang jepitan besi: ± 4–5 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena proses handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Kawat bulu premium (pipe cleaner chenille)\n" +
                    "Jepitan rambut besi model buaya (alligator hair clip) yang kokoh\n" +
                    "\n" +
                    "Warna:\n" +
                    "Merah muda / soft pink (warna utama kelopak bunga)\n" +
                    "Putih kebiruan / light ice blue (warna lingkaran tengah bunga)\n" +
                    "Coklat tua / maroon gelap (warna inti pusat bunga)\n" +
                    "Aksen tambahan: silver (warna jepitan besi)";
        } else if (produk.nama.equalsIgnoreCase("Jepitan Topi")) {
            return "Jepitan Topi handmade yang unik dan lucu, cocok untuk aksesoris rambut sehari-hari.\n" +
                    "\n" +
                    "Detail Produk:\n" +
                    "Ukuran:\n" +
                    "Diameter topi: ± 6–7 cm\n" +
                    "Tinggi topi: ± 2.5–3.5 cm\n" +
                    "Panjang jepitan besi: ± 4–5 cm\n" +
                    "(Ukuran bisa sedikit berbeda karena proses handmade)\n" +
                    "\n" +
                    "Bahan:\n" +
                    "Kawat bulu premium (pipe cleaner chenille)\n" +
                    "Manik resin/plastik dekoratif berbentuk pita\n" +
                    "Jepitan rambut besi model buaya (alligator hair clip) yang kokoh\n" +
                    "\n" +
                    "Warna:\n" +
                    "Khaki / coklat muda hangat (warna utama topi)\n" +
                    "Coklat tua / dark brown (warna tali melingkar pada topi)\n" +
                    "Putih mutiara / pearl white (aksen kancing pita dekoratif)\n" +
                    "Aksen tambahan: silver (warna jepitan besi di bagian bawah)";
        }

        return "Produk handmade lokal yang unik, cantik, dan dibuat dengan penuh kreativitas.";
    }


    private int[] getGambarDetailProduk(ProdukItem produk) {

        // BUKET
        if (produk.nama.equalsIgnoreCase("Buket Daisy")) {
            return new int[]{R.drawable.aa, R.drawable.aaa};
        } else if (produk.nama.equalsIgnoreCase("Buket Mawar")) {
            return new int[]{R.drawable.bb, R.drawable.bbb};
        } else if (produk.nama.equalsIgnoreCase("Buket Lily")) {
            return new int[]{R.drawable.cc, R.drawable.ccc};
        } else if (produk.nama.equalsIgnoreCase("Buket Bunga Matahari")) {
            return new int[]{R.drawable.dd, R.drawable.ddd};
        } else if (produk.nama.equalsIgnoreCase("Buket Lavender")) {
            return new int[]{R.drawable.ee, R.drawable.eee};

            // GANCI
        } else if (produk.nama.equalsIgnoreCase("Ganci Cermin")) {
            return new int[]{R.drawable.gbr3, R.drawable.gbr222};
        } else if (produk.nama.equalsIgnoreCase("Ganci Custom")) {
            return new int[]{R.drawable.gbr2, R.drawable.gbr22};
        } else if (produk.nama.equalsIgnoreCase("Ganci Seventeen")) {
            return new int[]{R.drawable.produk1, R.drawable.gbr11};
        } else if (produk.nama.equalsIgnoreCase("Ganci Ghost Charm")) {
            return new int[]{R.drawable.gbr4, R.drawable.gbr66};
        } else if (produk.nama.equalsIgnoreCase("Ganci Ring")) {
            return new int[]{R.drawable.gbr5, R.drawable.gbr55};

            // PAJANGAN
        } else if (produk.nama.equalsIgnoreCase("Boneka Koala")) {
            return new int[]{R.drawable.produk2, R.drawable.produk33};
        } else if (produk.nama.equalsIgnoreCase("Boneka Bebek")) {
            return new int[]{R.drawable.produk3, R.drawable.produk22};
        } else if (produk.nama.equalsIgnoreCase("Sovenir")) {
            return new int[]{R.drawable.produk4, R.drawable.produk44};
        } else if (produk.nama.equalsIgnoreCase("Tatakan Meja")) {
            return new int[]{R.drawable.produk5, R.drawable.produk55};
        } else if (produk.nama.equalsIgnoreCase("Tas Botol")) {
            return new int[]{R.drawable.produk6, R.drawable.produk66};

            // AKSESORIS
        } else if (produk.nama.equalsIgnoreCase("Tas Crem")) {
            return new int[]{R.drawable.ktg1, R.drawable.ktg11};
        } else if (produk.nama.equalsIgnoreCase("Tas Selempang")) {
            return new int[]{R.drawable.ktg2, R.drawable.ktg33};
        } else if (produk.nama.equalsIgnoreCase("Tas Pouch")) {
            return new int[]{R.drawable.ktg3, R.drawable.ktg22};
        } else if (produk.nama.equalsIgnoreCase("Jepitan Gerbera")) {
            return new int[]{R.drawable.ktg4, R.drawable.ktg44};
        } else if (produk.nama.equalsIgnoreCase("Jepitan Topi")) {
            return new int[]{R.drawable.ktg5, R.drawable.ktg55};
        }

        return new int[]{produk.gambar};
    }
    private void toggleLove(ImageView btn, String productName, String harga, int gambar) {
        if (favoriteViewModel.isFavorite(productName)) {
            favoriteViewModel.removeFavorite(productName);

            btn.setImageResource(R.drawable.ic_heart_outline);
            btn.setTag("outline");

            Toast.makeText(getContext(), productName + " dihapus dari favorit", Toast.LENGTH_SHORT).show();
        } else {
            favoriteViewModel.addFavorite(new FavoriteProduct(productName, harga, gambar));

            btn.setImageResource(R.drawable.ic_heart_filled);
            btn.setTag("filled");

            Toast.makeText(getContext(), productName + " masuk ke favorit", Toast.LENGTH_SHORT).show();
        }
    }

    private void sembunyikanSectionKategoriTambahan() {
        if (sectionKategoriProduk != null) {
            sectionKategoriProduk.setVisibility(View.GONE);
        }

        if (gridBuket != null) gridBuket.setVisibility(View.GONE);
        if (gridGanci != null) gridGanci.setVisibility(View.GONE);
        if (gridPajangan != null) gridPajangan.setVisibility(View.GONE);
        if (gridAkses != null) gridAkses.setVisibility(View.GONE);
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    private int ubahHargaKeAngka(String hargaText) {
        try {
            String angka = hargaText
                    .replace("Rp", "")
                    .replace(".", "")
                    .replace(",", "")
                    .trim();

            return Integer.parseInt(angka);
        } catch (Exception e) {
            return 0;
        }
    }

    // Model data produk khusus halaman Search
    private static class ProdukItem {
        String nama;
        String harga;
        int gambar;
        String kategori;
        boolean isPopuler;

        ProdukItem(String nama, String harga, int gambar, String kategori, boolean isPopuler) {
            this.nama = nama;
            this.harga = harga;
            this.gambar = gambar;
            this.kategori = kategori;
            this.isPopuler = isPopuler;
        }
    }
}
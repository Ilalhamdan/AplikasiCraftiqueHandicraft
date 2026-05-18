package id.jumyarti.aplikasicraftiquehandicraft;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.net.URLEncoder;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;



public class CartFragment extends Fragment {

    private LinearLayout listCart;
    private TextView txtCartKosong, txtTotalItem, txtTotalBelanja;
    private Button btnCancel, btnBuy;
    private CartViewModel cartViewModel;

    public CartFragment() {
        // Constructor kosong wajib untuk Fragment
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        listCart = view.findViewById(R.id.listCart);
        txtCartKosong = view.findViewById(R.id.txtCartKosong);
        txtTotalItem = view.findViewById(R.id.txtTotalItem);
        txtTotalBelanja = view.findViewById(R.id.txtTotalBelanja);
        btnCancel = view.findViewById(R.id.btnCancel);
        btnBuy = view.findViewById(R.id.btnBuy);

        cartViewModel = new ViewModelProvider(requireActivity()).get(CartViewModel.class);

        cartViewModel.getCartList().observe(getViewLifecycleOwner(), list -> {
            tampilkanKeranjang(list);
        });

        btnCancel.setOnClickListener(v -> {
            cartViewModel.clearCart();
            Toast.makeText(getContext(), "Keranjang dibatalkan", Toast.LENGTH_SHORT).show();
        });

        btnBuy.setOnClickListener(v -> {
            ArrayList<Produk> list = cartViewModel.getCartList().getValue();

            if (list == null || list.isEmpty()) {
                Toast.makeText(getContext(), "Keranjang masih kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            String pesan = buatPesanWhatsApp(list);
            kirimKeWhatsApp(pesan);
        });

        return view;
    }

    private void tampilkanKeranjang(ArrayList<Produk> list) {
        listCart.removeAllViews();

        if (list == null || list.isEmpty()) {
            txtCartKosong.setVisibility(View.VISIBLE);
            txtTotalItem.setText("Total Item: 0");
            txtTotalBelanja.setText("Total price: Rp 0");
            return;
        }

        txtCartKosong.setVisibility(View.GONE);

        Map<String, CartGroup> grouped = new LinkedHashMap<>();

        int totalItem = 0;
        int totalBelanja = 0;

        for (Produk produk : list) {
            String key = produk.getName();

            if (!grouped.containsKey(key)) {
                grouped.put(key, new CartGroup(produk, 1));
            } else {
                CartGroup group = grouped.get(key);
                group.qty = group.qty + 1;
            }

            totalItem++;
            totalBelanja += produk.getPrice();
        }

        for (CartGroup group : grouped.values()) {
            listCart.addView(buatItemCart(group.produk, group.qty));
        }

        txtTotalItem.setText("Total Item: " + totalItem);
        txtTotalBelanja.setText("Total price: " + formatRupiah(totalBelanja));
    }

    private View buatItemCart(Produk produk, int qty) {
        CardView cardView = new CardView(requireContext());

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, dpToPx(6));

        cardView.setLayoutParams(cardParams);
        cardView.setRadius(dpToPx(22));
        cardView.setCardElevation(dpToPx(2));
        cardView.setUseCompatPadding(true);
        cardView.setCardBackgroundColor(android.graphics.Color.parseColor("#B78490"));

        LinearLayout row = new LinearLayout(requireContext());
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(dpToPx(12), dpToPx(10), dpToPx(12), dpToPx(10));
        row.setGravity(android.view.Gravity.CENTER_VERTICAL);

        ImageView img = new ImageView(requireContext());
        img.setImageResource(produk.getImageRes());
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);

        LinearLayout.LayoutParams imgParams =
                new LinearLayout.LayoutParams(dpToPx(72), dpToPx(72));
        img.setLayoutParams(imgParams);

        LinearLayout info = new LinearLayout(requireContext());
        info.setOrientation(LinearLayout.VERTICAL);
        info.setPadding(dpToPx(12), 0, 0, 0);

        LinearLayout.LayoutParams infoParams =
                new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        info.setLayoutParams(infoParams);

        TextView nama = new TextView(requireContext());
        nama.setText(produk.getName());
        nama.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        nama.setTextSize(15);
        nama.setTypeface(null, android.graphics.Typeface.BOLD);

        TextView deskripsi = new TextView(requireContext());
        deskripsi.setText(produk.getDescription());
        deskripsi.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        deskripsi.setTextSize(11);

        TextView harga = new TextView(requireContext());
        harga.setText(formatRupiah(produk.getPrice() * qty));
        harga.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        harga.setTextSize(12);
        harga.setTypeface(null, android.graphics.Typeface.BOLD);

        LinearLayout qtyRow = new LinearLayout(requireContext());
        qtyRow.setOrientation(LinearLayout.HORIZONTAL);
        qtyRow.setGravity(android.view.Gravity.CENTER_VERTICAL);
        qtyRow.setPadding(0, dpToPx(8), 0, 0);

        TextView btnMinus = new TextView(requireContext());
        btnMinus.setText("−");
        btnMinus.setTextSize(22);
        btnMinus.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        btnMinus.setPadding(dpToPx(10), 0, dpToPx(10), 0);

        TextView txtQty = new TextView(requireContext());
        txtQty.setText(String.valueOf(qty));
        txtQty.setTextSize(15);
        txtQty.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        txtQty.setTypeface(null, android.graphics.Typeface.BOLD);
        txtQty.setPadding(dpToPx(8), 0, dpToPx(8), 0);

        TextView btnPlus = new TextView(requireContext());
        btnPlus.setText("+");
        btnPlus.setTextSize(20);
        btnPlus.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        btnPlus.setPadding(dpToPx(10), 0, dpToPx(10), 0);

        qtyRow.addView(btnMinus);
        qtyRow.addView(txtQty);
        qtyRow.addView(btnPlus);

        info.addView(nama);
        info.addView(deskripsi);
        info.addView(qtyRow);
        info.addView(harga);

        TextView btnDelete = new TextView(requireContext());
        btnDelete.setText("×");
        btnDelete.setTextSize(20);
        btnDelete.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        btnDelete.setPadding(dpToPx(8), 0, dpToPx(8), 0);

        btnPlus.setOnClickListener(v -> {
            cartViewModel.addToCart(produk);
        });

        btnMinus.setOnClickListener(v -> {
            cartViewModel.removeOneFromCart(produk.getName());
        });

        btnDelete.setOnClickListener(v -> {
            cartViewModel.removeAllByName(produk.getName());
        });

        row.addView(img);
        row.addView(info);
        row.addView(btnDelete);

        cardView.addView(row);

        return cardView;
    }

    private String buatPesanWhatsApp(ArrayList<Produk> list) {
        StringBuilder pesan = new StringBuilder();
        pesan.append("Halo, saya ingin melakukan pembelian:\n\n");

        Map<String, CartGroup> grouped = new LinkedHashMap<>();

        int totalBelanja = 0;

        for (Produk produk : list) {
            String key = produk.getName();

            if (!grouped.containsKey(key)) {
                grouped.put(key, new CartGroup(produk, 1));
            } else {
                CartGroup group = grouped.get(key);
                group.qty = group.qty + 1;
            }

            totalBelanja += produk.getPrice();
        }

        int no = 1;

        for (CartGroup group : grouped.values()) {
            Produk produk = group.produk;
            int subtotal = produk.getPrice() * group.qty;

            pesan.append(no).append(". ")
                    .append(produk.getName())
                    .append("\nKategori: ")
                    .append(produk.getDescription())
                    .append("\nJumlah: ")
                    .append(group.qty)
                    .append("\nSubtotal: ")
                    .append(formatRupiah(subtotal))
                    .append("\n\n");

            no++;
        }

        pesan.append("Total Belanja: ")
                .append(formatRupiah(totalBelanja));

        return pesan.toString();
    }

    private void kirimKeWhatsApp(String pesan) {
        try {
            String encodedPesan = URLEncoder.encode(pesan, "UTF-8");

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://wa.me/6283879251650?text=" + encodedPesan));

            startActivity(intent);

        } catch (Exception e) {
            Toast.makeText(getContext(), "WhatsApp tidak dapat dibuka", Toast.LENGTH_SHORT).show();
        }
    }

    private String formatRupiah(int angka) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return formatter.format(angka).replace(",00", "");
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    private static class CartGroup {
        Produk produk;
        int qty;

        CartGroup(Produk produk, int qty) {
            this.produk = produk;
            this.qty = qty;
        }
    }
}
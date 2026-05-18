package id.jumyarti.aplikasicraftiquehandicraft;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.util.ArrayList;

public class LoveFragment extends Fragment {

    private GridLayout gridFavorite;
    private TextView txtFavoritKosong;
    private FavoriteViewModel favoriteViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_love, container, false);

        gridFavorite = view.findViewById(R.id.gridFavorite);
        txtFavoritKosong = view.findViewById(R.id.txtFavoritKosong);

        favoriteViewModel = new ViewModelProvider(requireActivity()).get(FavoriteViewModel.class);

        favoriteViewModel.getFavoriteList().observe(getViewLifecycleOwner(), list -> {
            tampilkanFavorite(list);
        });

        return view;
    }

    private void tampilkanFavorite(ArrayList<FavoriteProduct> list) {
        gridFavorite.removeAllViews();

        if (list == null || list.isEmpty()) {
            txtFavoritKosong.setVisibility(View.VISIBLE);
            return;
        }

        txtFavoritKosong.setVisibility(View.GONE);

        for (FavoriteProduct product : list) {
            gridFavorite.addView(buatCardFavorite(product));
        }
    }

    private View buatCardFavorite(FavoriteProduct product) {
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
        btnLove.setImageResource(R.drawable.ic_heart_filled);
        btnLove.setColorFilter(android.graphics.Color.parseColor("#8F4C5A"));

        RelativeLayout.LayoutParams loveParams =
                new RelativeLayout.LayoutParams(dpToPx(24), dpToPx(24));
        loveParams.addRule(RelativeLayout.ALIGN_PARENT_END);
        btnLove.setLayoutParams(loveParams);

        ImageView imgProduk = new ImageView(requireContext());
        imgProduk.setId(View.generateViewId());
        imgProduk.setImageResource(product.getGambar());
        imgProduk.setScaleType(ImageView.ScaleType.CENTER_CROP);

        RelativeLayout.LayoutParams imgParams =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dpToPx(105));
        imgParams.addRule(RelativeLayout.BELOW, btnLove.getId());
        imgParams.setMargins(0, dpToPx(8), 0, 0);
        imgProduk.setLayoutParams(imgParams);

        TextView txtNama = new TextView(requireContext());
        txtNama.setId(View.generateViewId());
        txtNama.setText(product.getNama());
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
        txtHarga.setText(product.getHarga());
        txtHarga.setTextColor(android.graphics.Color.parseColor("#F3E8D6"));
        txtHarga.setTextSize(12);

        RelativeLayout.LayoutParams hargaParams =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
        hargaParams.addRule(RelativeLayout.BELOW, txtNama.getId());
        txtHarga.setLayoutParams(hargaParams);

        btnLove.setOnClickListener(v -> {
            favoriteViewModel.removeFavorite(product.getNama());
        });

        wrapper.addView(btnLove);
        wrapper.addView(imgProduk);
        wrapper.addView(txtNama);
        wrapper.addView(txtHarga);

        cardView.addView(wrapper);

        return cardView;
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}
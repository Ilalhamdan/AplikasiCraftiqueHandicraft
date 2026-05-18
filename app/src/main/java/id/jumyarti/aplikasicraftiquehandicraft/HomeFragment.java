package id.jumyarti.aplikasicraftiquehandicraft;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

public class HomeFragment extends Fragment {

    private RecyclerView productRecyclerView;
    private TextView btnExploreHome;

    private LinearLayout catHomeBuket, catHomeGanci, catHomePajangan, catHomeAkses;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Tombol Explore di banner Home
        btnExploreHome = view.findViewById(R.id.btnExploreHome);

        if (btnExploreHome != null) {
            btnExploreHome.setOnClickListener(v -> {
                if (getActivity() instanceof CatalogActivity) {
                    ((CatalogActivity) getActivity()).openSearchFragment();
                }
            });
        }

        // Klik icon kategori di Home
        catHomeBuket = view.findViewById(R.id.catHomeBuket);
        catHomeGanci = view.findViewById(R.id.catHomeGanci);
        catHomePajangan = view.findViewById(R.id.catHomePajangan);
        catHomeAkses = view.findViewById(R.id.catHomeAkses);

        if (catHomeBuket != null) {
            catHomeBuket.setOnClickListener(v -> bukaKategori("Buket"));
        }

        if (catHomeGanci != null) {
            catHomeGanci.setOnClickListener(v -> bukaKategori("Ganci"));
        }

        if (catHomePajangan != null) {
            catHomePajangan.setOnClickListener(v -> bukaKategori("Pajangan"));
        }

        if (catHomeAkses != null) {
            catHomeAkses.setOnClickListener(v -> bukaKategori("Aksesoris"));
        }

        // RecyclerView Produk
        productRecyclerView = view.findViewById(R.id.productRecyclerView);

        LinearLayoutManager layoutManager =
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);

        productRecyclerView.setLayoutManager(layoutManager);

        ProductSliderAdapter adapter = new ProductSliderAdapter();
        productRecyclerView.setAdapter(adapter);

        LinearSnapHelper snapHelper = new LinearSnapHelper();
        snapHelper.attachToRecyclerView(productRecyclerView);

        int middlePosition = Integer.MAX_VALUE / 2;
        int startPosition = middlePosition - (middlePosition % adapter.getRealItemCount());

        productRecyclerView.post(() -> {
            int itemWidth = dpToPx(108);
            int offset = 0;

            layoutManager.scrollToPositionWithOffset(startPosition, offset);

            applyTransformations(productRecyclerView);
        });

        productRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                applyTransformations(recyclerView);
            }
        });

        return view;
    }

    private void bukaKategori(String kategori) {
        if (getActivity() instanceof CatalogActivity) {
            ((CatalogActivity) getActivity()).openSearchFragmentWithCategory(kategori);
        }
    }

    private void applyTransformations(RecyclerView recyclerView) {
        int centerX = recyclerView.getWidth() / 2;

        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View child = recyclerView.getChildAt(i);

            int childCenterX = (child.getLeft() + child.getRight()) / 2;
            int distanceFromCenter = childCenterX - centerX;
            int absDistance = Math.abs(distanceFromCenter);

            float maxDistance = recyclerView.getWidth() / 2f;
            float normalized = Math.min(absDistance / maxDistance, 1f);

            float scale = 1.0f - (0.12f * normalized);
            child.setScaleX(scale);
            child.setScaleY(scale);

            child.setAlpha(1.0f - (0.15f * normalized));

            float rotationY = -8f * (distanceFromCenter / maxDistance);
            child.setRotationY(rotationY);

            child.setTranslationX(0);
            child.setTranslationZ(1.0f - normalized);
            child.setCameraDistance(12000);
        }
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}
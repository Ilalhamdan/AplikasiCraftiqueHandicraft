package id.jumyarti.aplikasicraftiquehandicraft;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ProductSliderAdapter extends RecyclerView.Adapter<ProductSliderAdapter.ProductViewHolder> {

    private final int[] images = {
            R.drawable.gambar1, // Buket
            R.drawable.gambar2, // Ganci
            R.drawable.gambar3, // Pajangan
            R.drawable.gambar4, // Aksesoris
            R.drawable.gambar5, // Boneka
            R.drawable.gambar6, // Tas
            R.drawable.gambar7  // Gift Box
    };

    private final String[] names = {
            "Ganci",
            "Pajangan",
            "Buket",
            "Ganci Bunga",
            "Jepitan",
            "Pajangan Dinding",
            "Jepitan Bintang"
    };

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_slider_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        int realPosition = position % images.length;
        holder.imgProduct.setImageResource(images[realPosition]);
        holder.txtProductName.setText(names[realPosition]);
    }

    @Override
    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    // Method ini harus ada agar dipanggil di HomeFragment
    public int getRealItemCount() {
        return images.length;
    }

    // KESALAHAN UTAMA: Anda harus menambahkan class ini di bawah
    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView txtProductName;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            txtProductName = itemView.findViewById(R.id.txtProductName);
        }
    }
}
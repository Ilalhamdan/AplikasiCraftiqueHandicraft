package id.jumyarti.aplikasicraftiquehandicraft;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProdukKategoriAdapter extends RecyclerView.Adapter<ProdukKategoriAdapter.ViewHolder> {

    private List<ProdukKategori> listProduk;

    public ProdukKategoriAdapter(List<ProdukKategori> listProduk) {
        this.listProduk = listProduk;
    }

    @NonNull
    @Override
    public ProdukKategoriAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produk_kategori, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProdukKategoriAdapter.ViewHolder holder, int position) {
        ProdukKategori produk = listProduk.get(position);

        holder.txtNamaProduk.setText(produk.getNama());
        holder.txtHargaProduk.setText(produk.getHarga());
        holder.imgProduk.setImageResource(produk.getGambar());
    }

    @Override
    public int getItemCount() {
        return listProduk.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgProduk;
        TextView txtNamaProduk, txtHargaProduk;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgProduk = itemView.findViewById(R.id.imgProdukKategori);
            txtNamaProduk = itemView.findViewById(R.id.txtNamaProdukKategori);
            txtHargaProduk = itemView.findViewById(R.id.txtHargaProdukKategori);
        }
    }
}
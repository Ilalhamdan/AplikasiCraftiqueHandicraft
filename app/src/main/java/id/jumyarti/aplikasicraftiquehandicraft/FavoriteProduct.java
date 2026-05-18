package id.jumyarti.aplikasicraftiquehandicraft;

public class FavoriteProduct {

    private String nama;
    private String harga;
    private int gambar;

    public FavoriteProduct(String nama, String harga, int gambar) {
        this.nama = nama;
        this.harga = harga;
        this.gambar = gambar;
    }

    public String getNama() {
        return nama;
    }

    public String getHarga() {
        return harga;
    }

    public int getGambar() {
        return gambar;
    }
}
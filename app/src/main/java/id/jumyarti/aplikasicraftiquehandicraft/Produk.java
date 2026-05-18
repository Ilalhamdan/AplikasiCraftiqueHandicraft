package id.jumyarti.aplikasicraftiquehandicraft;

public class Produk {
    private String name;
    private String description;
    private int price;
    private int imageRes;

    public Produk(String name, String description, int price, int imageRes) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageRes = imageRes;
    }

    // WAJIB: Tambahkan ini agar CartViewModel tidak error
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getPrice() {
        return price;
    }

    public int getImageRes() {
        return imageRes;
    }
}
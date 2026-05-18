package id.jumyarti.aplikasicraftiquehandicraft;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

public class CartViewModel extends ViewModel {

    private final MutableLiveData<ArrayList<Produk>> cartList =
            new MutableLiveData<>(new ArrayList<>());

    public LiveData<ArrayList<Produk>> getCartList() {
        return cartList;
    }

    public void addToCart(Produk produk) {
        ArrayList<Produk> currentList = cartList.getValue();

        if (currentList == null) {
            currentList = new ArrayList<>();
        }

        currentList.add(produk);
        cartList.setValue(currentList);
    }

    public void removeOneFromCart(String productName) {
        ArrayList<Produk> currentList = cartList.getValue();

        if (currentList == null) {
            return;
        }

        for (int i = 0; i < currentList.size(); i++) {
            if (currentList.get(i).getName().equalsIgnoreCase(productName)) {
                currentList.remove(i);
                break;
            }
        }

        cartList.setValue(currentList);
    }

    public void removeAllByName(String productName) {
        ArrayList<Produk> currentList = cartList.getValue();

        if (currentList == null) {
            return;
        }

        for (int i = currentList.size() - 1; i >= 0; i--) {
            if (currentList.get(i).getName().equalsIgnoreCase(productName)) {
                currentList.remove(i);
            }
        }

        cartList.setValue(currentList);
    }

    public void clearCart() {
        cartList.setValue(new ArrayList<>());
    }

    public int getTotalBelanja() {
        ArrayList<Produk> currentList = cartList.getValue();
        int total = 0;

        if (currentList != null) {
            for (Produk produk : currentList) {
                total += produk.getPrice();
            }
        }

        return total;
    }
}
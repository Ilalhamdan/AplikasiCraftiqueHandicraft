package id.jumyarti.aplikasicraftiquehandicraft;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

public class FavoriteViewModel extends ViewModel {

    private final MutableLiveData<ArrayList<FavoriteProduct>> favoriteList =
            new MutableLiveData<>(new ArrayList<>());

    public LiveData<ArrayList<FavoriteProduct>> getFavoriteList() {
        return favoriteList;
    }

    public void addFavorite(FavoriteProduct product) {
        ArrayList<FavoriteProduct> currentList = favoriteList.getValue();

        if (currentList == null) {
            currentList = new ArrayList<>();
        }

        if (!isFavorite(product.getNama())) {
            currentList.add(product);
            favoriteList.setValue(currentList);
        }
    }

    public void removeFavorite(String namaProduk) {
        ArrayList<FavoriteProduct> currentList = favoriteList.getValue();

        if (currentList == null) {
            return;
        }

        for (int i = 0; i < currentList.size(); i++) {
            if (currentList.get(i).getNama().equalsIgnoreCase(namaProduk)) {
                currentList.remove(i);
                break;
            }
        }

        favoriteList.setValue(currentList);
    }

    public boolean isFavorite(String namaProduk) {
        ArrayList<FavoriteProduct> currentList = favoriteList.getValue();

        if (currentList == null) {
            return false;
        }

        for (FavoriteProduct product : currentList) {
            if (product.getNama().equalsIgnoreCase(namaProduk)) {
                return true;
            }
        }

        return false;
    }
}
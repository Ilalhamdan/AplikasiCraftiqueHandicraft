package id.jumyarti.aplikasicraftiquehandicraft;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class LocationFragment extends Fragment {

    private MapView map = null;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Configuration.getInstance().load(getContext(), PreferenceManager.getDefaultSharedPreferences(getContext()));
        return inflater.inflate(R.layout.fragment_location, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Setup Peta (OSMDroid)
        map = view.findViewById(R.id.map);
        if (map != null) {
            map.setTileSource(TileSourceFactory.MAPNIK);
            map.setMultiTouchControls(true);
            GeoPoint startPoint = new GeoPoint(-6.3478, 106.7412); // Koordinat outlet
            map.getController().setZoom(17.0);
            map.getController().setCenter(startPoint);

            Marker startMarker = new Marker(map);
            startMarker.setPosition(startPoint);
            startMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            startMarker.setTitle("Craftique");
            map.getOverlays().add(startMarker);
        }

        // 2. Inisialisasi Komponen UI
        CardView outletCard = view.findViewById(R.id.outlet_card); // Kartu Outlet
        CardView inst = view.findViewById(R.id.card_instagram);
        CardView tiktok = view.findViewById(R.id.card_tiktok);
        CardView wa = view.findViewById(R.id.card_whatsapp);
        ImageButton call = view.findViewById(R.id.btn_call);


        // 3. Listener Klik Kartu Outlet ke Google Maps
        if (outletCard != null) {
            outletCard.setOnClickListener(v -> {
                // Kamu bisa pakai koordinat agar lebih presisi
                openGoogleMaps("-6.295018319771134, 106.77208163792656", "Craftique Outlet Pusat");
            });
        }

        // 4. Setup Sosmed & Call
        if (inst != null) inst.setOnClickListener(v -> openLink("http://instagram.com/_u/ilalhamdan_qodu", "com.instagram.android"));
        if (tiktok != null) tiktok.setOnClickListener(v -> openLink("https://www.tiktok.com/@craftique.store", "com.zhiliaoapp.musically"));
        if (wa != null) wa.setOnClickListener(v -> openLink("https://api.whatsapp.com/send?phone=6289509311908", "com.whatsapp"));
        if (call != null) call.setOnClickListener(v -> startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:089509311908"))));
    }

    // Method khusus untuk membuka Google Maps
    private void openGoogleMaps(String koordinat, String label) {
        // Uri geo:0,0?q=lat,lon(label)
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + koordinat + "(" + Uri.encode(label) + ")");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        try {
            startActivity(mapIntent);
        } catch (ActivityNotFoundException e) {
            // Jika aplikasi Google Maps tidak ada, buka lewat browser
            String url = "https://www.google.com/maps/search/?api=1&query=" + koordinat;
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        }
    }

    private void openLink(String url, String packageName) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        intent.setPackage(packageName);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        }
    }

    @Override public void onResume() { super.onResume(); if (map != null) map.onResume(); }
    @Override public void onPause() { super.onPause(); if (map != null) map.onPause(); }
}
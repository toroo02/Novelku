package com.example.novelku;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class Beranda extends Fragment {

    private RecyclerView imageSliderRecyclerView;
    private ImageSliderAdapter imageSliderAdapter;
    private LinearLayoutManager layoutManager;
    private List<Integer> imageList;

    private Timer autoScrollTimer;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_beranda, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Siapkan data gambar
        prepareImageData();

        // 2. Inisialisasi RecyclerView
        imageSliderRecyclerView = view.findViewById(R.id.imageSliderRecyclerView);
        layoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        imageSliderRecyclerView.setLayoutManager(layoutManager);

        // 3. Atur Adapter
        imageSliderAdapter = new ImageSliderAdapter(getContext(), imageList);
        imageSliderRecyclerView.setAdapter(imageSliderAdapter);

        // 4. Gunakan PagerSnapHelper agar item berhenti tepat di tengah
        PagerSnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(imageSliderRecyclerView);

        // 5. Mulai auto-scroll
        startAutoScroll();
    }

    private void prepareImageData() {
        imageList = new ArrayList<>();
        // Ganti dengan nama file gambar Anda di folder res/drawable
        imageList.add(R.drawable.blackclover);
        imageList.add(R.drawable.bleach);
        imageList.add(R.drawable.naruto);
        imageList.add(R.drawable.boruto);
        // Tambahkan gambar lain jika ada
    }

    private void startAutoScroll() {
        // Hentikan timer lama jika ada untuk mencegah duplikasi
        stopAutoScroll();
        autoScrollTimer = new Timer();
        autoScrollTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                handler.post(() -> {
                    int currentPosition = layoutManager.findFirstVisibleItemPosition();
                    int nextPosition = (currentPosition + 1) % imageSliderAdapter.getItemCount();
                    imageSliderRecyclerView.smoothScrollToPosition(nextPosition);
                });
            }
        }, 5000, 5000); // Delay 5 detik, interval 5 detik
    }

    private void stopAutoScroll() {
        if (autoScrollTimer != null) {
            autoScrollTimer.cancel();
            autoScrollTimer = null;
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        // Hentikan auto-scroll saat fragment tidak aktif
        stopAutoScroll();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Mulai kembali auto-scroll saat fragment aktif
        startAutoScroll();
    }
}

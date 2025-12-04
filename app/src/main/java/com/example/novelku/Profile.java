package com.example.novelku;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Profile extends Fragment {

    private TextView tvNamaPengguna;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvNamaPengguna = view.findViewById(R.id.nama);
        loadUserProfile();
    }

    private void loadUserProfile() {
        // Ambil SharedPreferences yang SAMA dengan saat Login/Register
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);

        // Ambil data (default value null jika tidak ada)
        String email = sharedPreferences.getString("USER_EMAIL", null);

        if (email != null) {
            // Logic memisahkan nama dari email (contoh: budi@gmail.com -> budi)
            String username;
            if (email.contains("@")) {
                username = email.split("@")[0];
            } else {
                username = email;
            }
            tvNamaPengguna.setText(username);
        } else {
            tvNamaPengguna.setText("Tamu");
        }
    }
}
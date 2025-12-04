package com.example.novelku;

import android.content.Context; // Tambahkan import ini
import android.content.SharedPreferences; // Tambahkan import ini
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Login extends Fragment {

    Database db;
    EditText etEmail, etPassword;
    Button btnLogin, btnToRegister;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        db = new Database(getActivity());

        etEmail = view.findViewById(R.id.etEmailLogin);
        etPassword = view.findViewById(R.id.etPasswordLogin);
        btnLogin = view.findViewById(R.id.btnLogin);
        btnToRegister = view.findViewById(R.id.btnToRegister);

        // Logic Login
        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            // (Saya menghapus tulisan 'share' yang error disini)

            if(email.equals("") || password.equals("")) {
                Toast.makeText(getActivity(), "Silakan isi email dan password", Toast.LENGTH_SHORT).show();
            } else {
                // Cek kredensial ke Database
                Boolean checkUserPass = db.checkUser(email, password);
                if(checkUserPass) {
                    Toast.makeText(getActivity(), "Login Berhasil", Toast.LENGTH_SHORT).show();

                    // --- TAMBAHAN KODE: SIMPAN SESSION ---
                    SharedPreferences sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("USER_EMAIL", email); // Simpan email yang diketik
                    editor.apply();
                    // -------------------------------------

                    // Pindah ke Home (Menu Utama)
                    Navigation.findNavController(view).navigate(R.id.action_login_to_home);
                } else {
                    Toast.makeText(getActivity(), "Email atau Password Salah", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Logic Pindah ke Halaman Register
        btnToRegister.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.action_login_to_register);
        });

        return view;
    }
}
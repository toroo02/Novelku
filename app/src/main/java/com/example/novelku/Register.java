package com.example.novelku;

import android.content.Context; // Tambahkan import
import android.content.SharedPreferences; // Tambahkan import
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Register extends Fragment {

    Database db;
    EditText etEmail, etPassword, etConfirmPassword;
    Button btnRegister, btnToLogin;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_register, container, false);

        db = new Database(getActivity());

        etEmail = view.findViewById(R.id.etEmailReg);
        etPassword = view.findViewById(R.id.etPasswordReg);
        etConfirmPassword = view.findViewById(R.id.etConfirmPassword);
        btnRegister = view.findViewById(R.id.btnRegister);
        btnToLogin = view.findViewById(R.id.btnToLogin);

        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();
            String confirmPass = etConfirmPassword.getText().toString();

            if(email.equals("") || password.equals("") || confirmPass.equals("")) {
                Toast.makeText(getActivity(), "Semua kolom harus diisi", Toast.LENGTH_SHORT).show();
            } else {
                if(password.equals(confirmPass)) {
                    Boolean checkUserEmail = db.checkEmail(email);
                    if(!checkUserEmail) {
                        Boolean insert = db.insertUser(email, password);
                        if(insert) {
                            Toast.makeText(getActivity(), "Registrasi Berhasil!", Toast.LENGTH_SHORT).show();

                            // --- TAMBAHAN KODE: SIMPAN SESSION ---
                            // Agar setelah daftar, user langsung dianggap login
                            SharedPreferences sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putString("USER_EMAIL", email);
                            editor.apply();
                            // -------------------------------------

                            // Langsung ke Home saja agar UX lebih baik, atau ke Login jika ingin user login manual
                            // Jika ingin langsung masuk aplikasi:
                            // Navigation.findNavController(view).navigate(R.id.action_register_to_home);

                            // Jika ingin ke login dulu (sesuai kode awal anda):
                            Navigation.findNavController(view).navigate(R.id.action_register_to_login);
                        } else {
                            Toast.makeText(getActivity(), "Registrasi Gagal", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(getActivity(), "Email sudah terdaftar!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getActivity(), "Password tidak sama", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnToLogin.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.action_register_to_login);
        });

        return view;
    }
}
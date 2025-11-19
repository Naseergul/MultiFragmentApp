package com.example.multifragmentapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SettingsFragment extends Fragment {

    private EditText etUsername, etEmail, etPassword;
    private Switch switchNotifications;
    private Button btnSave, btnReset;

    private static final String PREFS_NAME = "user_prefs";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        etUsername = view.findViewById(R.id.et_username);
        etEmail = view.findViewById(R.id.et_email);
        etPassword = view.findViewById(R.id.et_password);
        switchNotifications = view.findViewById(R.id.switch_notifications);
        btnSave = view.findViewById(R.id.btn_save);
        btnReset = view.findViewById(R.id.btn_reset);

        loadPreferences();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savePreferences();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearPreferences();
            }
        });

        return view;
    }

    private void loadPreferences() {
        Context ctx = requireContext();
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        etUsername.setText(prefs.getString("username", ""));
        etEmail.setText(prefs.getString("email", ""));
        etPassword.setText(prefs.getString("password", ""));
        switchNotifications.setChecked(prefs.getBoolean("notifications", false));
    }

    private void savePreferences() {
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        boolean notifications = switchNotifications.isChecked();

        // Basic validation
        if (TextUtils.isEmpty(username)) {
            etUsername.setError("Enter username");
            etUsername.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(email) || !email.contains("@")) {
            etEmail.setError("Enter valid email");
            etEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(password) || password.length() < 4) {
            etPassword.setError("Password must be at least 4 characters");
            etPassword.requestFocus();
            return;
        }

        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("username", username);
        editor.putString("email", email);
        editor.putString("password", password);
        editor.putBoolean("notifications", notifications);
        editor.apply(); // persist

        Toast.makeText(requireContext(), "Preferences saved", Toast.LENGTH_SHORT).show();
    }

    private void clearPreferences() {
        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();

        // clear fields
        etUsername.setText("");
        etEmail.setText("");
        etPassword.setText("");
        switchNotifications.setChecked(false);

        Toast.makeText(requireContext(), "Preferences reset", Toast.LENGTH_SHORT).show();
    }
}

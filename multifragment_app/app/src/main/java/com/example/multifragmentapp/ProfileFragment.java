package com.example.multifragmentapp;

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

public class ProfileFragment extends Fragment {

    private TextView tvUsername, tvEmail, tvNotifications;
    private static final String PREFS_NAME = "user_prefs";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        tvUsername = view.findViewById(R.id.tv_username);
        tvEmail = view.findViewById(R.id.tv_email);
        tvNotifications = view.findViewById(R.id.tv_notifications);
        return view;
    }

    // update UI whenever fragment becomes visible (including after returning or app restart)
    @Override
    public void onResume() {
        super.onResume();
        loadPreferences();
    }

    private void loadPreferences() {
        Context ctx = requireContext();
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String username = prefs.getString("username", "Not set");
        String email = prefs.getString("email", "Not set");
        boolean notifications = prefs.getBoolean("notifications", false);

        tvUsername.setText("Username: " + username);
        tvEmail.setText("Email: " + email);
        tvNotifications.setText("Notifications: " + (notifications ? "On" : "Off"));
    }
}

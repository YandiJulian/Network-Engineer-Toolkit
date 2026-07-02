package com.yandiyulyan.nocassistantpro.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.yandiyulyan.nocassistantpro.R;
import com.yandiyulyan.nocassistantpro.activities.LoginActivity;
import com.yandiyulyan.nocassistantpro.preferences.SessionManager;

import android.widget.TextView;

import com.yandiyulyan.nocassistantpro.activities.AboutActivity;
import com.yandiyulyan.nocassistantpro.activities.AccessibilityActivity;

public class ProfileFragment extends Fragment {

    Button btnLogout;

    TextView tvAbout, tvAccessibility;

    public ProfileFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_profile,
                container,
                false);

        tvAbout = view.findViewById(R.id.tvAbout);

        tvAccessibility =
                view.findViewById(R.id.tvAccessibility);

        btnLogout = view.findViewById(R.id.btnLogout);

        btnLogout.setOnClickListener(v -> {

            SessionManager sessionManager =
                    new SessionManager(getActivity());

            sessionManager.setLogin(false);

            Intent intent =
                    new Intent(getActivity(),
                            LoginActivity.class);

            startActivity(intent);

            requireActivity().finish();

        });

        tvAbout.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            getActivity(),
                            AboutActivity.class));

        });

        tvAccessibility.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            getActivity(),
                            AccessibilityActivity.class));

        });

        return view;
    }
}
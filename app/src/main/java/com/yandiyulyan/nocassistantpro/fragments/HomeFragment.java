package com.yandiyulyan.nocassistantpro.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.yandiyulyan.nocassistantpro.R;
import com.yandiyulyan.nocassistantpro.database.DatabaseHelper;

public class HomeFragment extends Fragment {

    TextView tvTotalIncident;
    TextView tvResolvedTicket;
    TextView tvOpenTicket;

    DatabaseHelper databaseHelper;

    public HomeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false);

        tvTotalIncident =
                view.findViewById(R.id.tvTotalIncident);

        tvResolvedTicket =
                view.findViewById(R.id.tvResolvedTicket);

        tvOpenTicket =
                view.findViewById(R.id.tvOpenTicket);

        databaseHelper =
                new DatabaseHelper(getActivity());

        int total =
                databaseHelper.getTotalIncident();

        int open =
                databaseHelper.getOpenIncident();

        int resolved =
                databaseHelper.getResolvedIncident();

        tvTotalIncident.setText(
                String.valueOf(total));

        tvOpenTicket.setText(
                String.valueOf(open));

        tvResolvedTicket.setText(
                String.valueOf(resolved));

        return view;
    }
}
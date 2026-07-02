package com.yandiyulyan.nocassistantpro.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import com.yandiyulyan.nocassistantpro.R;
import com.yandiyulyan.nocassistantpro.activities.AddIncidentActivity;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yandiyulyan.nocassistantpro.adapters.IncidentAdapter;
import com.yandiyulyan.nocassistantpro.database.DatabaseHelper;
import com.yandiyulyan.nocassistantpro.models.Incident;

import java.util.List;

public class IncidentFragment extends Fragment {

    FloatingActionButton btnAddIncident;

    RecyclerView recyclerIncident;

    DatabaseHelper databaseHelper;

    List<Incident> incidentList;

    IncidentAdapter incidentAdapter;

    public IncidentFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_incident,
                container,
                false);

        btnAddIncident = view.findViewById(R.id.btnAddIncident);

        recyclerIncident = view.findViewById(R.id.recyclerIncident);

        databaseHelper = new DatabaseHelper(getActivity());

        incidentList = databaseHelper.getAllIncidents();

        incidentAdapter = new IncidentAdapter(incidentList);

        recyclerIncident.setLayoutManager(
                new LinearLayoutManager(getActivity()));

        recyclerIncident.setAdapter(incidentAdapter);

        btnAddIncident.setOnClickListener(v -> {

            Intent intent = new Intent(
                    getActivity(),
                    AddIncidentActivity.class);

            startActivity(intent);

        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        incidentList.clear();

        incidentList.addAll(
                databaseHelper.getAllIncidents());

        incidentAdapter.notifyDataSetChanged();
    }
}
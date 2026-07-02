package com.yandiyulyan.nocassistantpro.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.yandiyulyan.nocassistantpro.R;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.yandiyulyan.nocassistantpro.database.DatabaseHelper;
import com.yandiyulyan.nocassistantpro.models.Incident;

import android.widget.Spinner;
import android.widget.ArrayAdapter;

public class AddIncidentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_incident);

        etTicketId = findViewById(R.id.etTicketId);
        etCustomer = findViewById(R.id.etCustomer);
        spSeverity = findViewById(R.id.spSeverity);
        etRootCause = findViewById(R.id.etRootCause);
        etActionTaken = findViewById(R.id.etActionTaken);
        spStatus = findViewById(R.id.spStatus);
        etDate = findViewById(R.id.etDate);

        btnSave = findViewById(R.id.btnSave);

        String[] severityList = {
                "Critical",
                "Major",
                "Minor"
        };

        ArrayAdapter<String> severityAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        severityList);

        spSeverity.setAdapter(severityAdapter);

        String[] statusList = {
                "Open",
                "Resolved"
        };

        ArrayAdapter<String> statusAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        statusList);

        spStatus.setAdapter(statusAdapter);

        etTicketId.setContentDescription(
                "Input Ticket ID");

        etCustomer.setContentDescription(
                "Input Nama Customer");

        etRootCause.setContentDescription(
                "Input Root Cause");

        etActionTaken.setContentDescription(
                "Input Action Taken");

        spSeverity.setContentDescription(
                "Pilih Severity Gangguan");

        spStatus.setContentDescription(
                "Pilih Status Gangguan");

        etDate.setContentDescription(
                "Input Tanggal Gangguan");

        btnSave.setContentDescription(
                "Tombol Simpan Incident");

        databaseHelper = new DatabaseHelper(this);

        btnSave.setOnClickListener(v -> {

            Incident incident = new Incident();

            incident.setTicketId(etTicketId.getText().toString());
            incident.setCustomer(etCustomer.getText().toString());
            incident.setSeverity(spSeverity.getSelectedItem().toString());
            incident.setStatus(spStatus.getSelectedItem().toString());
            incident.setRootCause(etRootCause.getText().toString());
            incident.setActionTaken(etActionTaken.getText().toString());
            incident.setDate(etDate.getText().toString());

            long result = databaseHelper.addIncident(incident);

            if (result > 0) {

                Toast.makeText(
                        AddIncidentActivity.this,
                        "Incident berhasil disimpan",
                        Toast.LENGTH_SHORT
                ).show();

                btnSave.announceForAccessibility(
                        "Incident berhasil disimpan");

                finish();

            } else {

                Toast.makeText(
                        AddIncidentActivity.this,
                        "Gagal menyimpan incident",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

    }

    EditText etTicketId, etCustomer,
            etRootCause, etActionTaken, etDate;

    Spinner spSeverity, spStatus;

    Button btnSave;

    DatabaseHelper databaseHelper;

}
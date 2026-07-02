package com.yandiyulyan.nocassistantpro.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.yandiyulyan.nocassistantpro.R;

import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.yandiyulyan.nocassistantpro.database.DatabaseHelper;
import com.yandiyulyan.nocassistantpro.models.Incident;

import android.widget.Spinner;
import android.widget.ArrayAdapter;

public class EditIncidentActivity extends AppCompatActivity {

    EditText etTicketId, etCustomer,
            etRootCause, etActionTaken, etDate;

    Spinner spSeverity, spStatus;

    Button btnUpdate, btnDelete;

    int incidentId;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_incident);

        etTicketId = findViewById(R.id.etTicketId);
        etCustomer = findViewById(R.id.etCustomer);
        spSeverity = findViewById(R.id.spSeverity);
        spStatus = findViewById(R.id.spStatus);
        etRootCause = findViewById(R.id.etRootCause);
        etActionTaken = findViewById(R.id.etActionTaken);
        etDate = findViewById(R.id.etDate);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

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

        btnUpdate.setContentDescription(
                "Tombol Update Incident");

        btnDelete.setContentDescription(
                "Tombol Hapus Incident");

        databaseHelper = new DatabaseHelper(this);

        incidentId = getIntent().getIntExtra("id", 0);


        etTicketId.setText(
                getIntent().getStringExtra("ticketId"));

        etCustomer.setText(
                getIntent().getStringExtra("customer"));
        String severity =
                getIntent().getStringExtra("severity");

        String status =
                getIntent().getStringExtra("status");

        spSeverity.setSelection(
                severityAdapter.getPosition(severity));

        spStatus.setSelection(
                statusAdapter.getPosition(status));

        etRootCause.setText(
                getIntent().getStringExtra("rootCause"));

        etActionTaken.setText(
                getIntent().getStringExtra("actionTaken"));

        etDate.setText(
                getIntent().getStringExtra("date"));

        btnUpdate.setOnClickListener(v -> {

            Incident incident = new Incident();

            incident.setId(incidentId);

            incident.setTicketId(
                    etTicketId.getText().toString());

            incident.setCustomer(
                    etCustomer.getText().toString());

            incident.setSeverity(
                    spSeverity.getSelectedItem().toString());

            incident.setStatus(
                    spStatus.getSelectedItem().toString());

            incident.setRootCause(
                    etRootCause.getText().toString());

            incident.setActionTaken(
                    etActionTaken.getText().toString());

            incident.setDate(
                    etDate.getText().toString());

            int result = databaseHelper.updateIncident(incident);

            if(result > 0){

                Toast.makeText(
                        this,
                        "Incident berhasil diupdate",
                        Toast.LENGTH_SHORT
                ).show();

                btnUpdate.announceForAccessibility(
                        "Incident berhasil diperbarui");

                finish();

            }

        });

        btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Delete Incident")
                    .setMessage("Yakin ingin menghapus incident ini?")
                    .setPositiveButton("Ya", (dialog, which) -> {

                        int result =
                                databaseHelper.deleteIncident(
                                        incidentId);

                        if(result > 0){

                            Toast.makeText(
                                    this,
                                    "Incident berhasil dihapus",
                                    Toast.LENGTH_SHORT
                            ).show();

                            btnDelete.announceForAccessibility(
                                    "Incident berhasil dihapus");

                            finish();

                        }

                    })
                    .setNegativeButton("Batal", null)
                    .show();

        });
    }
}
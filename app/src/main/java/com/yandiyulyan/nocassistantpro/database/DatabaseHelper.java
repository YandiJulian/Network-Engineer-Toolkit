package com.yandiyulyan.nocassistantpro.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import com.yandiyulyan.nocassistantpro.models.Incident;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "noc_assistant.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_INCIDENT = "incident";

    public static final String COL_ID = "id";
    public static final String COL_TICKET_ID = "ticket_id";
    public static final String COL_CUSTOMER = "customer";
    public static final String COL_SEVERITY = "severity";
    public static final String COL_ROOT_CAUSE = "root_cause";
    public static final String COL_ACTION_TAKEN = "action_taken";
    public static final String COL_STATUS = "status";
    public static final String COL_DATE = "date";

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_TABLE = "CREATE TABLE " + TABLE_INCIDENT + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_TICKET_ID + " TEXT,"
                + COL_CUSTOMER + " TEXT,"
                + COL_SEVERITY + " TEXT,"
                + COL_ROOT_CAUSE + " TEXT,"
                + COL_ACTION_TAKEN + " TEXT,"
                + COL_STATUS + " TEXT,"
                + COL_DATE + " TEXT"
                + ")";

        db.execSQL(CREATE_TABLE);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INCIDENT);
        onCreate(db);

    }

    public long addIncident(Incident incident) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_TICKET_ID, incident.getTicketId());
        values.put(COL_CUSTOMER, incident.getCustomer());
        values.put(COL_SEVERITY, incident.getSeverity());
        values.put(COL_ROOT_CAUSE, incident.getRootCause());
        values.put(COL_ACTION_TAKEN, incident.getActionTaken());
        values.put(COL_STATUS, incident.getStatus());
        values.put(COL_DATE, incident.getDate());

        long result = db.insert(TABLE_INCIDENT, null, values);

        db.close();

        return result;
    }

    public List<Incident> getAllIncidents() {

        List<Incident> incidentList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_INCIDENT +
                        " ORDER BY " + COL_ID + " DESC",
                null);

        if (cursor.moveToFirst()) {

            do {

                Incident incident = new Incident();

                incident.setId(
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow(COL_ID)));

                incident.setTicketId(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_TICKET_ID)));

                incident.setCustomer(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_CUSTOMER)));

                incident.setSeverity(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_SEVERITY)));

                incident.setRootCause(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_ROOT_CAUSE)));

                incident.setActionTaken(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_ACTION_TAKEN)));

                incident.setStatus(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_STATUS)));

                incident.setDate(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COL_DATE)));

                incidentList.add(incident);

            } while (cursor.moveToNext());

        }

        cursor.close();
        db.close();

        return incidentList;
    }

public int updateIncident(Incident incident) {

    SQLiteDatabase db = this.getWritableDatabase();

    ContentValues values = new ContentValues();

    values.put(COL_TICKET_ID, incident.getTicketId());
    values.put(COL_CUSTOMER, incident.getCustomer());
    values.put(COL_SEVERITY, incident.getSeverity());
    values.put(COL_ROOT_CAUSE, incident.getRootCause());
    values.put(COL_ACTION_TAKEN, incident.getActionTaken());
    values.put(COL_STATUS, incident.getStatus());
    values.put(COL_DATE, incident.getDate());

    int result = db.update(
            TABLE_INCIDENT,
            values,
            COL_ID + "=?",
            new String[]{
                    String.valueOf(incident.getId())
            });

    db.close();

    return result;
}
    public int deleteIncident(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_INCIDENT,
                COL_ID + "=?",
                new String[]{
                        String.valueOf(id)
                });

        db.close();

        return result;
    }

    public int getTotalIncident() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_INCIDENT,
                null);

        int total = 0;

        if(cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }

    public int getOpenIncident() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " +
                        TABLE_INCIDENT +
                        " WHERE status='Open'",
                null);

        int total = 0;

        if(cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }

    public int getResolvedIncident() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " +
                        TABLE_INCIDENT +
                        " WHERE status='Resolved'",
                null);

        int total = 0;

        if(cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }

}

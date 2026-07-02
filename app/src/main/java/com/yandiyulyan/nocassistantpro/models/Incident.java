package com.yandiyulyan.nocassistantpro.models;

public class Incident {

    private int id;
    private String ticketId;
    private String customer;
    private String severity;
    private String rootCause;
    private String actionTaken;
    private String status;
    private String date;

    public Incident() {
    }

    public Incident(int id, String ticketId, String customer,
                    String severity, String rootCause,
                    String actionTaken, String status,
                    String date) {

        this.id = id;
        this.ticketId = ticketId;
        this.customer = customer;
        this.severity = severity;
        this.rootCause = rootCause;
        this.actionTaken = actionTaken;
        this.status = status;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getRootCause() {
        return rootCause;
    }

    public void setRootCause(String rootCause) {
        this.rootCause = rootCause;
    }

    public String getActionTaken() {
        return actionTaken;
    }

    public void setActionTaken(String actionTaken) {
        this.actionTaken = actionTaken;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
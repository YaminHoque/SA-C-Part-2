package model;

public class Appointment {
    private String appointmentId;
    private String patientId;
    private String clinicianId;
    private String date;
    private String time;
    private String type;
    private String status;

    public Appointment(String appointmentId, String patientId, String clinicianId, 
                       String date, String time, String type, String status) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.clinicianId = clinicianId;
        this.date = date;
        this.time = time;
        this.type = type;
        this.status = status;
    }

    // Getters
    public String getAppointmentId() { return appointmentId; }
    public String getPatientId() { return patientId; }
    public String getClinicianId() { return clinicianId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getType() { return type; }
    public String getStatus() { return status; }
    
    // toString for debugging
    @Override
    public String toString() {
        return "Appt: " + appointmentId + " (" + date + " " + time + ")";
    }
}
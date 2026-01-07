package model;

public class Prescription {
    // Fields matching your CSV columns
    private String prescriptionId;
    private String patientId;
    private String clinicianId;
    private String date;
    private String medication;
    private String dosage;
    private String status;

    public Prescription(String prescriptionId, String patientId, String clinicianId, 
                        String date, String medication, String dosage, String status) {
        this.prescriptionId = prescriptionId;
        this.patientId = patientId;
        this.clinicianId = clinicianId;
        this.date = date;
        this.medication = medication;
        this.dosage = dosage;
        this.status = status;
    }

    // Getters
    public String getPrescriptionId() { return prescriptionId; }
    public String getPatientId() { return patientId; }
    public String getClinicianId() { return clinicianId; }
    public String getDate() { return date; }
    public String getMedication() { return medication; }
    public String getDosage() { return dosage; }
    public String getStatus() { return status; }
    
    @Override
    public String toString() {
        return "Rx: " + medication + " (" + status + ")";
    }
}
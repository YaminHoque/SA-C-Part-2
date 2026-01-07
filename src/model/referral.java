package model;

public class Referral {
    private String referralId;
    private String patientId;
    private String referringClinicianId;
    private String date;
    private String urgency;
    private String status;

    public Referral(String referralId, String patientId, String referringClinicianId, 
                    String date, String urgency, String status) {
        this.referralId = referralId;
        this.patientId = patientId;
        this.referringClinicianId = referringClinicianId;
        this.date = date;
        this.urgency = urgency;
        this.status = status;
    }

    // Getters
    public String getReferralId() { return referralId; }
    public String getPatientId() { return patientId; }
    public String getReferringClinicianId() { return referringClinicianId; }
    public String getDate() { return date; }
    public String getUrgency() { return urgency; }
    public String getStatus() { return status; }
}
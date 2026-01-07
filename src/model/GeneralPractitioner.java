package model;

public class GeneralPractitioner extends Doctor {
    
    private String practiceName; // Matches -practiceName [cite: 37]

    // Constructor matching the parent Doctor class + practiceName
    public GeneralPractitioner(String doctorId, String name, String specialty, String practiceName) {
        super(doctorId, name, specialty); // Pass shared info to Doctor class
        this.practiceName = practiceName;
    }

    @Override
    public void createReferral(Patient p) {
        // We will add the Singleton logic here later
        System.out.println("GP Referral created for patient: " + p.getPatient_id());
    }

    // Getter for practiceName
    public String getPracticeName() {
        return practiceName;
    }
}


package model;

import java.util.ArrayList;

// Matches "Doctor" in your diagram [cite: 27]
public abstract class Doctor {
    protected String doctorId;   // Matches -doctorID [cite: 24]
    protected String name;       // Matches -name [cite: 24]
    protected String specialty;  // Matches -specialty [cite: 26]
    
    // You likely have a list of patients in your diagram [cite: 28]
    protected ArrayList<Patient> patientList; 

    public Doctor(String doctorId, String name, String specialty) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
        this.patientList = new ArrayList<>();
    }

    // Abstract methods force the children to implement them
    public abstract void createReferral(Patient p); // Matches +createReferral() [cite: 32]

    // Getters
    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
}
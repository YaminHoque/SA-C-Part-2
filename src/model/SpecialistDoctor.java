package model;

public class SpecialistDoctor extends Doctor {
    private String department; // Matches -department [cite: 41]

    public SpecialistDoctor(String doctorId, String name, String specialty, String department) {
        super(doctorId, name, specialty);
        this.department = department;
    }

    @Override
    public void createReferral(Patient p) {
        // Specialists can refer too, but maybe differently
        System.out.println("Specialist Referral created.");
    }
    
    public void reviewReferral() { // Matches +reviewReferral() [cite: 43]
        // Logic for reviewing
    }

     // Getter method (Fixes "value not used" warning)
    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        // Now when you print a Specialist, it shows their department!
        return super.toString() + " [Department: " + department + "]";
    }
}
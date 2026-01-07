public class Main {
    public static void main(String[] args) {
        System.out.println("--- SYSTEM STARTUP ---");

        model.DataManager dm = new model.DataManager();
        
        // 1. Load ALL Data
        java.util.ArrayList<model.Patient> patients = dm.loadPatients("data/patients.csv");
        java.util.ArrayList<model.Doctor> doctors = dm.loadClinicians("data/clinicians.csv");
        java.util.ArrayList<model.Appointment> appointments = dm.loadAppointments("data/appointments.csv");
        java.util.ArrayList<model.Prescription> prescriptions = dm.loadPrescriptions("data/prescriptions.csv");
        
        // NEW FILES
        java.util.ArrayList<model.Referral> referrals = dm.loadReferrals("data/referrals.csv");
        java.util.ArrayList<model.Facility> facilities = dm.loadFacilities("data/facilities.csv");
        java.util.ArrayList<model.Staff> staff = dm.loadStaff("data/staff.csv");

        System.out.println("Loaded " + patients.size() + " patients.");
        System.out.println("Loaded " + doctors.size() + " doctors.");
        System.out.println("Loaded " + appointments.size() + " appointments.");
        System.out.println("Loaded " + prescriptions.size() + " prescriptions.");
        System.out.println("Loaded " + referrals.size() + " referrals.");
        System.out.println("Loaded " + facilities.size() + " facilities.");
        System.out.println("Loaded " + staff.size() + " staff.");

        // 2. Launch GUI
        System.out.println("\n--- LAUNCHING GUI ---");
        javax.swing.SwingUtilities.invokeLater(() -> {
            view.MainFrame frame = new view.MainFrame();

            frame.setPatientData(patients);
            frame.setDoctorData(doctors);
            frame.setAppointmentData(appointments);
            frame.setPrescriptionData(prescriptions);
            
            // NEW SETTERS
            frame.setReferralData(referrals);
            frame.setFacilityData(facilities);
            frame.setStaffData(staff);
            
            frame.setVisible(true);
        });
    }
}
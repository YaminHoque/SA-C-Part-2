import model.DataManager;
import model.Doctor;
import model.Patient;
import model.Appointment; // Import the new class
import view.MainFrame;
import javax.swing.SwingUtilities;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- SYSTEM STARTUP ---");

        DataManager dm = new DataManager();
        
        // 1. Load All Data
        ArrayList<Patient> patients = dm.loadPatients("data/patients.csv");
        ArrayList<Doctor> doctors = dm.loadClinicians("data/clinicians.csv");
        
        // NEW: Load Appointments
        // Make sure the file is named "appointments.csv" in your "data" folder!
        ArrayList<Appointment> appointments = dm.loadAppointments("data/appointments.csv");

        System.out.println("Loaded " + patients.size() + " patients.");
        System.out.println("Loaded " + doctors.size() + " doctors.");
        System.out.println("Loaded " + appointments.size() + " appointments.");

        System.out.println("\n--- LAUNCHING GUI ---");
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();

            // 2. Pass Data to GUI
            frame.setPatientData(patients);
            frame.setDoctorData(doctors);
            frame.setAppointmentData(appointments); // NEW
            
            frame.setVisible(true);
        });
    }
}
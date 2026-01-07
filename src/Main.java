import model.DataManager;
import model.Doctor;
import model.Patient;
import view.MainFrame; // Your GUI

import javax.swing.SwingUtilities;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- SYSTEM STARTUP ---");

        // 1. Initialize DataManager
        DataManager dm = new DataManager();
        
        // 2. Load Data (Using the "data/" folder path)
        ArrayList<Patient> patients = dm.loadPatients("data/patients.csv");
        ArrayList<Doctor> doctors = dm.loadClinicians("data/clinicians.csv");

        System.out.println("Loaded " + patients.size() + " patients.");
        System.out.println("Loaded " + doctors.size() + " doctors.");

        // ==========================================
        // PART 1: BACKEND TEST (Singleton Referral)
        // ==========================================
        if (patients.size() > 0 && doctors.size() > 0) {
            System.out.println("\n--- TESTING REFERRAL SYSTEM ---");
            
            Patient testPatient = patients.get(0);
            Doctor testDoctor = doctors.get(0);
            
            // Step A: Create the Referral
            // (This calls ReferralManager internally)
            testDoctor.createReferral(testPatient);
            
            // Step B: Verify it worked by reading the file back to the console
            System.out.println("\n--- VERIFYING FILE CONTENTS ---");
            try {
                // IMPORTANT: Ensure this path matches what you put in ReferralManager.java
                // If ReferralManager saves to "data/referral_output.txt", look there.
                File file = new File("data/referral_output.txt"); 
                
                if (file.exists()) {
                    System.out.println("SUCCESS: File found at: " + file.getAbsolutePath());
                    System.out.println("--- FILE CONTENT START ---");
                    
                    Scanner scanner = new Scanner(file);
                    while (scanner.hasNextLine()) {
                        System.out.println(scanner.nextLine());
                    }
                    scanner.close();
                    
                    System.out.println("--- FILE CONTENT END ---");
                } else {
                    System.err.println("WARNING: File created but not found at 'data/referral_output.txt'. Check ReferralManager path.");
                }
            } catch (Exception e) {
                System.err.println("Error reading back file: " + e.getMessage());
            }
        }

        // ==========================================
        // PART 2: LAUNCH GUI
        // ==========================================
      // ... inside the SwingUtilities.invokeLater block ...

      System.out.println("\n--- LAUNCHING GUI ---");
      SwingUtilities.invokeLater(() -> {
          MainFrame frame = new MainFrame();

          // Load Patients
          frame.setPatientData(patients);
          
          // NEW: Load Doctors
          frame.setDoctorData(doctors);
          
          frame.setVisible(true);
      });
    }
}
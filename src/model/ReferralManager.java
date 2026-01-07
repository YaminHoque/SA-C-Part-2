package model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

// THIS IS THE SINGLETON CLASS
public class ReferralManager {
    
    // 1. Static variable to hold the single instance
    private static ReferralManager instance;

    // 2. Private constructor: PREVENTS anyone from saying "new ReferralManager()"
    private ReferralManager() {
        System.out.println("Referral System Initialized.");
    }

    // 3. Public static method to get the single instance
    // "synchronized" makes it thread-safe (bonus points for knowing this!)
    public static synchronized ReferralManager getInstance() {
        if (instance == null) {
            instance = new ReferralManager();
        }
        return instance;
    }

    // ==========================================
    // BUSINESS LOGIC: Processing Referrals
    // ==========================================
    
    /**
     * Creates a referral and "sends an email" (writes to a text file).
     */
    public void createReferral(Doctor doctor, Patient patient, String urgency, String notes) {
        
        // Construct the "Email" content
        StringBuilder emailContent = new StringBuilder();
        emailContent.append("--- NEW REFERRAL ---\n");
        emailContent.append("Date: ").append(LocalDateTime.now()).append("\n");
        emailContent.append("From: ").append(doctor.getName()).append(" (").append(doctor.getSpecialty()).append(")\n");
        emailContent.append("To: Specialist Services\n");
        emailContent.append("Patient: ").append(patient.getFirst_name()).append(" ").append(patient.getLast_name());
        emailContent.append(" (ID: ").append(patient.getPatient_id()).append(")\n");
        emailContent.append("Urgency: ").append(urgency).append("\n");
        emailContent.append("Notes: ").append(notes).append("\n");
        emailContent.append("--------------------\n\n");

        // "Send" the email by saving it to a file
        persistReferral(emailContent.toString());
        
        System.out.println("Referral processed successfully for " + patient.getFirst_name());
    }

    private void persistReferral(String content) {
        // 1. Get the path to your User Home folder (Works on Mac & Windows)
        String userHome = System.getProperty("user.home");
        
        // 2. Build a path to the Desktop
        // Note: If you are on OneDrive/iCloud, it might be inside those folders, 
        // but this usually lands right on your screen.
        String desktopPath = userHome + "/Desktop/referral_output.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(desktopPath, true))) {
            writer.write(content);
            System.out.println("SUCCESS: Saved referral to: " + desktopPath); 
        } catch (IOException e) {
            System.err.println("Failed to save referral: " + e.getMessage());
        }
    }
}
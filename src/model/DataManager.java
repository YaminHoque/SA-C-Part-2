package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class DataManager {

    private static final String COMMA_DELIMITER = ",";

    // ==========================================
    // 1. LOAD PATIENTS
    // ==========================================
    public ArrayList<Patient> loadPatients(String filePath) {
        ArrayList<Patient> patientList = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // Skip header row

            while ((line = br.readLine()) != null) {
                String[] values = line.split(COMMA_DELIMITER, -1);

                // Ensure we have enough columns (14) before creating the object
                if (values.length >= 14) {
                    Patient p = new Patient(
                        values[0],  // patient_id
                        values[1],  // first_name
                        values[2],  // last_name
                        values[3],  // date_of_birth
                        values[4],  // nhs_number
                        values[5],  // gender
                        values[6],  // phone_number
                        values[7],  // email
                        values[8],  // address
                        values[9],  // postcode
                        values[10], // emergency_contact_name
                        values[11], // emergency_contact_phone
                        values[12], // registration_date
                        values[13]  // gp_surgery_id
                    );
                    patientList.add(p);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading Patients CSV: " + e.getMessage());
        }
        
        return patientList;
    }

    // ==========================================
    // 2. LOAD CLINICIANS (Doctors)
    // ==========================================
    public ArrayList<Doctor> loadClinicians(String filePath) {
        ArrayList<Doctor> doctors = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(COMMA_DELIMITER, -1);
                
                // Safety check for empty lines or broken rows
                if (data.length < 9) continue;  

                // Parsing columns based on your clinicians.csv structure:
                // [0]ID, [1]First, [2]Last, [3]Title, [4]Specialty ... [8]WorkplaceID
                String id = data[0];
                String name = data[1] + " " + data[2]; // Combine First + Last
                String title = data[3];       // "GP" or "Consultant"
                String specialty = data[4];   // e.g., "General Practice" or "Cardiology"
                String workplaceId = data[8]; // Used as Practice Name for GPs

                // POLYMORPHISM LOGIC: Decide which subclass to create
                if (title.equalsIgnoreCase("GP")) {
                    // Create GeneralPractitioner
                    // We use 'workplaceId' as the practice name
                    doctors.add(new GeneralPractitioner(id, name, specialty, workplaceId));
                    
                } else if (title.equalsIgnoreCase("Consultant")) {
                    // Create SpecialistDoctor
                    // We use 'specialty' as the department name (e.g., Cardiology Dept)
                    doctors.add(new SpecialistDoctor(id, name, specialty, specialty));
                }
                // Note: We ignore "Nurses" as they are not part of the Doctor hierarchy
            }
        } catch (IOException e) {
            System.err.println("Error reading Clinicians CSV: " + e.getMessage());
        }
        
        return doctors;
    }

    // Import Appointment at the top if needed (or use model.Appointment)
    // import model.Appointment; 

    public java.util.ArrayList<model.Appointment> loadAppointments(String filename) {
        java.util.ArrayList<model.Appointment> appointments = new java.util.ArrayList<>();
        
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filename))) {
            String line;
            // Skip the header row ("appointment_id,patient_id...")
            br.readLine(); 
            
            while ((line = br.readLine()) != null) {
                // Split by comma
                String[] values = line.split(",");
                
                // Ensure we have enough data (Your CSV has 13 columns, we need the first 9 safely)
                if (values.length >= 9) {
                    // Mapping columns based on your CSV structure:
                    // 0: A001 (ID)
                    // 1: P001 (Patient)
                    // 2: C001 (Clinician)
                    // 4: 2025-09-20 (Date)
                    // 5: 09:00 (Time)
                    // 7: Routine Consultation (Type)
                    // 8: Scheduled (Status)
                    
                    model.Appointment a = new model.Appointment(
                        values[0].trim(), // ID
                        values[1].trim(), // Patient
                        values[2].trim(), // Clinician
                        values[4].trim(), // Date
                        values[5].trim(), // Time
                        values[7].trim(), // Type
                        values[8].trim()  // Status
                    );
                    appointments.add(a);
                }
            }
        } catch (java.io.IOException e) {
            System.err.println("Error reading appointments: " + e.getMessage());
        }
        return appointments;
    }

    // --- PASTE THIS AT THE BOTTOM OF DataManager.java ---
    
    public java.util.ArrayList<model.Prescription> loadPrescriptions(String filename) {
        java.util.ArrayList<model.Prescription> prescriptions = new java.util.ArrayList<>();
        
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filename))) {
            String line;
            br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                
                // Your CSV has 15 columns. We need to be safe.
                if (values.length >= 13) {
                    model.Prescription p = new model.Prescription(
                        values[0].trim(),  // prescription_id
                        values[1].trim(),  // patient_id
                        values[2].trim(),  // clinician_id
                        values[4].trim(),  // prescription_date (Index 4 based on your file)
                        values[5].trim(),  // medication_name (Index 5)
                        values[6].trim(),  // dosage (Index 6)
                        values[12].trim()  // status (Index 12)
                    );
                    prescriptions.add(p);
                }
            }
        } catch (java.io.IOException e) {
            System.err.println("Error reading prescriptions: " + e.getMessage());
        }
        return prescriptions;
    }

    // --- INSERT THESE AT THE BOTTOM OF DataManager.java ---

    // 1. Load Referrals
 // --- INSERT THESE AT THE BOTTOM OF DataManager.java ---

    // 1. Load Referrals
    public java.util.ArrayList<model.Referral> loadReferrals(String filename) {
        java.util.ArrayList<model.Referral> list = new java.util.ArrayList<>();
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filename))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] v = line.split(",");
                if (v.length >= 12) { // Safety check
                    list.add(new model.Referral(v[0].trim(), v[1].trim(), v[2].trim(), v[6].trim(), v[7].trim(), v[11].trim()));
                }
            }
        } catch (java.io.IOException e) { System.err.println("Error loading referrals: " + e.getMessage()); }
        return list;
    }

    // 2. Load Facilities
    public java.util.ArrayList<model.Facility> loadFacilities(String filename) {
        java.util.ArrayList<model.Facility> list = new java.util.ArrayList<>();
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filename))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] v = line.split(",");
                if (v.length >= 4) {
                    list.add(new model.Facility(v[0].trim(), v[1].trim(), v[2].trim(), v[3].trim()));
                }
            }
        } catch (java.io.IOException e) { System.err.println("Error loading facilities: " + e.getMessage()); }
        return list;
    }

    // 3. Load Staff
    public java.util.ArrayList<model.Staff> loadStaff(String filename) {
        java.util.ArrayList<model.Staff> list = new java.util.ArrayList<>();
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filename))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] v = line.split(",");
                if (v.length >= 5) {
                    list.add(new model.Staff(v[0].trim(), v[1].trim(), v[2].trim(), v[3].trim(), v[4].trim()));
                }
            }
        } catch (java.io.IOException e) { System.err.println("Error loading staff: " + e.getMessage()); }
        return list;
    }
}
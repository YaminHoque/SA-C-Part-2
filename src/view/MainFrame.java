package view;

import model.Doctor; // Import Doctor
import model.Patient;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    // Components for Patients
    private JTable patientTable;
    private DefaultTableModel patientModel;

    // Components for Doctors (NEW)
    private JTable doctorTable;
    private DefaultTableModel doctorModel;

    public MainFrame() {
        // 1. Basic Window Setup
        setTitle("Hospital Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 2. Create the Tabs
        JTabbedPane tabbedPane = new JTabbedPane();

        // 3. Add Patient Tab
        tabbedPane.addTab("Patients", createPatientPanel());
        
        // 4. Add Doctor Tab (NEW)
        tabbedPane.addTab("Doctors", createDoctorPanel());

        // Add tabs to window
        add(tabbedPane, BorderLayout.CENTER);
    }

    // --- PATIENT PANEL ---
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "First Name", "Last Name", "Phone", "DoB"};
        patientModel = new DefaultTableModel(columns, 0);
        patientTable = new JTable(patientModel);
        panel.add(new JScrollPane(patientTable), BorderLayout.CENTER);
        return panel;
    }

    // --- DOCTOR PANEL (NEW) ---
    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Columns matching your CSV/Class structure
        String[] columns = {"ID", "Name", "Specialty", "Type", "Location"};
        
        doctorModel = new DefaultTableModel(columns, 0);
        doctorTable = new JTable(doctorModel);
        
        panel.add(new JScrollPane(doctorTable), BorderLayout.CENTER);
        return panel;
    }

    // --- DATA LOADERS ---
    
    public void setPatientData(ArrayList<Patient> patients) {
        patientModel.setRowCount(0);
        for (Patient p : patients) {
            Object[] row = {
                p.getPatient_id(),
                p.getFirst_name(),
                p.getLast_name(),
                p.getPhone_number(),
                p.getDate_of_birth()
            };
            patientModel.addRow(row);
        }
    }

    // NEW: Load Doctor Data into Table
    public void setDoctorData(ArrayList<Doctor> doctors) {
        doctorModel.setRowCount(0);
        for (Doctor d : doctors) {
            // "Polymorphism" in action: 
            // We can check if it's a GP or Specialist to get the specific location
            String type = "Doctor";
            String location = "N/A";

            if (d instanceof model.GeneralPractitioner) {
                type = "GP";
                location = ((model.GeneralPractitioner) d).getPracticeName();
            } else if (d instanceof model.SpecialistDoctor) {
                type = "Specialist";
                location = ((model.SpecialistDoctor) d).getDepartment();
            }

            Object[] row = {
                d.getDoctorId(),
                d.getName(),
                d.getSpecialty(),
                type,
                location
            };
            doctorModel.addRow(row);
        }
    }
}
package view;

import model.Doctor;
import model.Patient;
import model.Appointment; // Import the new class
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    // Components for Patients
    private JTable patientTable;
    private DefaultTableModel patientModel;

    // Components for Doctors
    private JTable doctorTable;
    private DefaultTableModel doctorModel;

    // Components for Appointments (NEW)
    private JTable appointmentTable;
    private DefaultTableModel appointmentModel;

    public MainFrame() {
        // 1. Basic Window Setup
        setTitle("Hospital Management System");
        setSize(900, 600); // Made it slightly wider for the new columns
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 2. Create the Tabs
        JTabbedPane tabbedPane = new JTabbedPane();

        // 3. Add Tabs
        tabbedPane.addTab("Patients", createPatientPanel());
        tabbedPane.addTab("Doctors", createDoctorPanel());
        tabbedPane.addTab("Appointments", createAppointmentPanel()); // NEW

        add(tabbedPane, BorderLayout.CENTER);
    }

    // ... (keep createPatientPanel and createDoctorPanel exactly as they were) ...
    // ... (I will re-include them for completeness below, but you can just add the new one) ...

    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "First Name", "Last Name", "Phone", "DoB"};
        patientModel = new DefaultTableModel(columns, 0);
        patientTable = new JTable(patientModel);
        panel.add(new JScrollPane(patientTable), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "Name", "Specialty", "Type", "Location"};
        doctorModel = new DefaultTableModel(columns, 0);
        doctorTable = new JTable(doctorModel);
        panel.add(new JScrollPane(doctorTable), BorderLayout.CENTER);
        return panel;
    }

    // --- NEW APPOINTMENT PANEL ---
    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Columns matching the fields we selected
        String[] columns = {"Appt ID", "Patient", "Doctor", "Date", "Time", "Type", "Status"};
        
        appointmentModel = new DefaultTableModel(columns, 0);
        appointmentTable = new JTable(appointmentModel);
        
        panel.add(new JScrollPane(appointmentTable), BorderLayout.CENTER);
        return panel;
    }

    // --- DATA LOADERS ---
    
    public void setPatientData(ArrayList<Patient> patients) {
        patientModel.setRowCount(0);
        for (Patient p : patients) {
            patientModel.addRow(new Object[]{
                p.getPatient_id(), p.getFirst_name(), p.getLast_name(), p.getPhone_number(), p.getDate_of_birth()
            });
        }
    }

    public void setDoctorData(ArrayList<Doctor> doctors) {
        doctorModel.setRowCount(0);
        for (Doctor d : doctors) {
            String type = "Doctor";
            String location = "N/A";
            if (d instanceof model.GeneralPractitioner) {
                type = "GP";
                location = ((model.GeneralPractitioner) d).getPracticeName();
            } else if (d instanceof model.SpecialistDoctor) {
                type = "Specialist";
                location = ((model.SpecialistDoctor) d).getDepartment();
            }
            doctorModel.addRow(new Object[]{
                d.getDoctorId(), d.getName(), d.getSpecialty(), type, location
            });
        }
    }

    // NEW: Load Appointments
    public void setAppointmentData(ArrayList<Appointment> appointments) {
        appointmentModel.setRowCount(0);
        for (Appointment a : appointments) {
            appointmentModel.addRow(new Object[]{
                a.getAppointmentId(),
                a.getPatientId(),
                a.getClinicianId(),
                a.getDate(),
                a.getTime(),
                a.getType(),
                a.getStatus()
            });
        }
    }
}
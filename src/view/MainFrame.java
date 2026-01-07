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

    private JTable prescriptionTable;
    private DefaultTableModel prescriptionModel;

    private JTable referralTable;
    private DefaultTableModel referralModel;
    
    private JTable facilityTable;
    private DefaultTableModel facilityModel;
    
    private JTable staffTable;
    private DefaultTableModel staffModel;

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
        tabbedPane.addTab("Prescriptions", createPrescriptionPanel());
        tabbedPane.addTab("Referrals", createReferralPanel());
        tabbedPane.addTab("Facilities", createFacilityPanel());
        tabbedPane.addTab("Staff", createStaffPanel());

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

    private JPanel createPrescriptionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"Rx ID", "Patient", "Doctor", "Medication", "Dosage"};
        prescriptionModel = new DefaultTableModel(columns, 0);
        prescriptionTable = new JTable(prescriptionModel);
        panel.add(new JScrollPane(prescriptionTable), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createReferralPanel() {
        JPanel p = new JPanel(new BorderLayout());
        String[] cols = {"ID", "Patient", "Ref. Clinician", "Date", "Urgency", "Status"};
        referralModel = new DefaultTableModel(cols, 0);
        referralTable = new JTable(referralModel);
        p.add(new JScrollPane(referralTable), BorderLayout.CENTER);
        return p;
    }

    private JPanel createFacilityPanel() {
        JPanel p = new JPanel(new BorderLayout());
        String[] cols = {"ID", "Name", "Type", "Address"};
        facilityModel = new DefaultTableModel(cols, 0);
        facilityTable = new JTable(facilityModel);
        p.add(new JScrollPane(facilityTable), BorderLayout.CENTER);
        return p;
    }

    private JPanel createStaffPanel() {
        JPanel p = new JPanel(new BorderLayout());
        String[] cols = {"ID", "Name", "Role", "Department"};
        staffModel = new DefaultTableModel(cols, 0);
        staffTable = new JTable(staffModel);
        p.add(new JScrollPane(staffTable), BorderLayout.CENTER);
        return p;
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

    public void setPrescriptionData(java.util.ArrayList<model.Prescription> prescriptions) {
        prescriptionModel.setRowCount(0);
        for (model.Prescription p : prescriptions) {
            prescriptionModel.addRow(new Object[]{
                p.getPrescriptionId(), p.getPatientId(), p.getClinicianId(), p.getMedication(), p.getDosage()
            });
        }
    }

    public void setReferralData(java.util.ArrayList<model.Referral> list) {
        referralModel.setRowCount(0);
        for (model.Referral r : list) referralModel.addRow(new Object[]{r.getReferralId(), r.getPatientId(), r.getReferringClinicianId(), r.getDate(), r.getUrgency(), r.getStatus()});
    }

    public void setFacilityData(java.util.ArrayList<model.Facility> list) {
        facilityModel.setRowCount(0);
        for (model.Facility f : list) facilityModel.addRow(new Object[]{f.getFacilityId(), f.getName(), f.getType(), f.getAddress()});
    }

    public void setStaffData(java.util.ArrayList<model.Staff> list) {
        staffModel.setRowCount(0);
        for (model.Staff s : list) staffModel.addRow(new Object[]{s.getStaffId(), s.getName(), s.getRole(), s.getDepartment()});
    }
}
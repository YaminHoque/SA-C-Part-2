package model;

public class Patient {
    // 1. Fixed the missing semicolon at the end of this list
    private String patient_id;
    private String first_name;
    private String last_name;
    private String date_of_birth;
    private String nhs_number;
    private String gender;
    private String phone_number;
    private String email;
    private String address;
    private String postcode;
    private String emergency_contact_name;
    private String emergency_contact_phone;
    private String registration_date;
    private String gp_surgery_id; 

    // 2. Fixed the Constructor to accept ALL fields and map them correctly
    public Patient(String patient_id, String first_name, String last_name, String date_of_birth, 
                   String nhs_number, String gender, String phone_number, String email, 
                   String address, String postcode, String emergency_contact_name, 
                   String emergency_contact_phone, String registration_date, String gp_surgery_id) {
        this.patient_id = patient_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.date_of_birth = date_of_birth;
        this.nhs_number = nhs_number;
        this.gender = gender;
        this.phone_number = phone_number;
        this.email = email;
        this.address = address;
        this.postcode = postcode;
        this.emergency_contact_name = emergency_contact_name;
        this.emergency_contact_phone = emergency_contact_phone;
        this.registration_date = registration_date;
        this.gp_surgery_id = gp_surgery_id;
    }

    // Getters and Setters
    public String getPatient_id() { return patient_id; }
    public void setPatient_id(String patient_id) { this.patient_id = patient_id; }

    public String getFirst_name() { return first_name; }
    public void setFirst_name(String first_name) { this.first_name = first_name; }

    public String getLast_name() { return last_name; }
    public void setLast_name(String last_name) { this.last_name = last_name; }

    public String getDate_of_birth() { return date_of_birth; }
    public void setDate_of_birth(String date_of_birth) { this.date_of_birth = date_of_birth; }

    public String getNhs_number() { return nhs_number; }
    public void setNhs_number(String nhs_number) { this.nhs_number = nhs_number; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhone_number() { return phone_number; }
    public void setPhone_number(String phone_number) { this.phone_number = phone_number; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPostcode() { return postcode; }
    public void setPostcode(String postcode) { this.postcode = postcode; }

    public String getEmergency_contact_name() { return emergency_contact_name; }
    public void setEmergency_contact_name(String emergency_contact_name) { this.emergency_contact_name = emergency_contact_name; }

    public String getEmergency_contact_phone() { return emergency_contact_phone; }
    public void setEmergency_contact_phone(String emergency_contact_phone) { this.emergency_contact_phone = emergency_contact_phone; }

    public String getRegistration_date() { return registration_date; }
    public void setRegistration_date(String registration_date) { this.registration_date = registration_date; }

    public String getGp_surgery_id() { return gp_surgery_id; }
    public void setGp_surgery_id(String gp_surgery_id) { this.gp_surgery_id = gp_surgery_id; }

    // Matches -age: int from diagram, but calculated dynamically
    public int getAge() {
        // Simplified logic for the assignment
        if (date_of_birth == null) return 0;
        String yearStr = date_of_birth.split("-")[0]; // Assuming YYYY-MM-DD
        int year = Integer.parseInt(yearStr);
        return 2026 - year; // Uses the assignment's "current year" context
    }

    // ==========================================
    // Methods from Class Diagram (Part 1 Design)
    // ==========================================

    // Matches +login() in your diagram
    public boolean login(String password) {
        // In a real app, check password. For this assignment, just return true.
        System.out.println("Patient " + this.first_name + " logged in.");
        return true;
    }

    // Matches +register() in your diagram
    public void register() {
        System.out.println("New patient registration process started for: " + this.first_name);
    }

    // Matches +bookAppointment()
    public void bookAppointment() {
        // You will likely link this to your AppointmentController later!
        System.out.println("Appointment booking initiated for patient ID: " + this.patient_id);
    }

    // Matches +cancelAppointment()
    public void cancelAppointment() {
        System.out.println("Appointment cancellation requested.");
    }

    // Matches +modifyAppointment()
    public void modifyAppointment() {
        System.out.println("Appointment modification requested.");
    }

    // 3. Completed the toString method so you can print patients easily
    @Override
    public String toString() {
        return first_name + " " + last_name + " (ID: " + patient_id + ")";
    }
}

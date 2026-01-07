package model;

public class Staff {
    private String staffId;
    private String firstName;
    private String lastName;
    private String role;
    private String department;

    public Staff(String staffId, String firstName, String lastName, String role, String department) {
        this.staffId = staffId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.department = department;
    }

    // Getters
    public String getStaffId() { return staffId; }
    public String getName() { return firstName + " " + lastName; }
    public String getRole() { return role; }
    public String getDepartment() { return department; }
}
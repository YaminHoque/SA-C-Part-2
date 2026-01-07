package model;

public class Facility {
    private String facilityId;
    private String name;
    private String type;
    private String address;

    public Facility(String facilityId, String name, String type, String address) {
        this.facilityId = facilityId;
        this.name = name;
        this.type = type;
        this.address = address;
    }

    // Getters needed by MainFrame
    public String getFacilityId() { return facilityId; }
    public String getName() { return name; }        // <--- This was missing/undefined
    public String getType() { return type; }        // <--- This was missing/undefined
    public String getAddress() { return address; }
}
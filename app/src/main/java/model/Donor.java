package model;

public class Donor {
    private String name, bloodGroup, location, phone;

    public Donor(String name, String bloodGroup, String location, String phone) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.location = location;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getBloodGroup() { return bloodGroup; }
    public String getLocation() { return location; }
    public String getPhone() { return phone; }
}

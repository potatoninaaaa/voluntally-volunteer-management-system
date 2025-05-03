package admin.model;

import java.io.Serializable;

public class Volunteers implements Serializable {
    private int volunteerID;
    private String volunteerName;
    private String contactInfo;
    private int age;
    private String gender;
    private String address;
    private String password;

    public Volunteers (int volunteerID, String volunteerName, String contactInfo, int age,
                       String gender, String address, String password){
        this.volunteerID = volunteerID;
        this.volunteerName = volunteerName;
        this.contactInfo = contactInfo;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.password = password;
    }

    // getters
    public int getVolunteerID() {
        return volunteerID;
    }

    public String getVolunteerName() {
        return volunteerName;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public String getPassword() {
        return password;
    }
}

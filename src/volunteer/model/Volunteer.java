package volunteer.model;

import java.io.Serializable;

public class Volunteer implements Serializable {
    private static final long serialVersionUID = 1L;
    String volunteerName, contactInfo, gender, address, password;
    int volunteerID, age;

    public Volunteer(int id, String name, String email, int age, String gender, String address, String password) {
        this.volunteerID = id;
        this.volunteerName = name;
        this.contactInfo = email;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.password = password;
    }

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

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setVolunteerID(int volunteerID) {
        this.volunteerID = volunteerID;
    }

    public void setVolunteerName(String volunteerName) {
        this.volunteerName = volunteerName;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

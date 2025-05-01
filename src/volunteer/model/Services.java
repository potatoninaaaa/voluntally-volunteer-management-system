package volunteer.model;

import java.io.Serializable;

public class Services implements Serializable {
    private int serviceID;
    private String serviceName;
    private String categoryName;
    private String location;
    private String startDate;
    private String startTime;
    private String endDate;
    private String endTime;
    private String serviceStatus;

    // Constructor, getters, and setters
    public Services(int serviceID, String serviceName, String categoryName, String location,
                              String startDate, String startTime, String endDate, String endTime, String serviceStatus) {
        this.serviceID = serviceID;
        this.serviceName = serviceName;
        this.categoryName = categoryName;
        this.location = location;
        this.startDate = startDate;
        this.startTime = startTime;
        this.endDate = endDate;
        this.endTime = endTime;
        this.serviceStatus = serviceStatus;
    }

    // Getters
    public int getServiceID() { return serviceID; }
    public String getServiceName() { return serviceName; }
    public String getCategoryName() { return categoryName; }
    public String getLocation() { return location; }
    public String getStartDate() { return startDate; }
    public String getStartTime() { return startTime; }
    public String getEndDate() { return endDate; }
    public String getEndTime() { return endTime; }
    public String getServiceStatus() { return serviceStatus; }
}

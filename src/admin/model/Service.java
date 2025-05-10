package admin.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

public class Service implements Serializable {
    private int serviceID;
    private String serviceName;
    private String categoryName;
    private int categoryID;
    private int coordinatorID;
    private String location;
    private Date startDate;
    private Timestamp startTime;
    private Date endDate;
    private Timestamp endTime;
    private String serviceStatus;
    private int volunteerCount;
    private String serviceDuration;

    public Service(int serviceID, String serviceName, String categoryName,
            int categoryID, int coordinatorID, String location,
            Date startDate, Timestamp startTime, Date endDate,
            Timestamp endTime, String serviceStatus, int volunteerCount, String serviceDuration) {
        this.serviceID = serviceID;
        this.serviceName = serviceName;
        this.categoryName = categoryName;
        this.categoryID = categoryID;
        this.coordinatorID = coordinatorID;
        this.location = location;
        this.startDate = startDate;
        this.startTime = startTime;
        this.endDate = endDate;
        this.endTime = endTime;
        this.serviceStatus = serviceStatus;
        this.volunteerCount = volunteerCount;
        this.serviceDuration = serviceDuration;
    }

    // Getters
    public int getServiceID() {
        return serviceID;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public int getCoordinatorID() {
        return coordinatorID;
    }

    public String getLocation() {
        return location;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Timestamp getStartTime() {
        return startTime;
    }

    public Date getEndDate() {
        return endDate;
    }

    public Timestamp getEndTime() {
        return endTime;
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    public int getVolunteerCount() {
        return volunteerCount;
    }

    public void setVolunteerCount(int volunteerCount) {
        this.volunteerCount = volunteerCount;
    }

    public String getServiceDuration() {
        return serviceDuration;
    }

    public void setServiceDuration(String serviceDuration) {
        this.serviceDuration = serviceDuration;
    }
}
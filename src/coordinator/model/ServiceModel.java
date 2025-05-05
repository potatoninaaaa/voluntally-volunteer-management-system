package coordinator.model;

import java.io.Serializable;
import java.util.List;

public class ServiceModel implements Serializable {
    private static final long serialVersionUID = 1L;
    private int serviceId;
    private String serviceName;
    private int categoryID;
    private int coordinatorID;
    private String categoryName;
    private String location;
    private String startDate;
    private String startTime;
    private String endDate;
    private String endTime;
    private String status;
    private List<String> beneficiaries;

    public ServiceModel(int serviceId, String serviceName, String categoryName, int coordinatorID, String location,
                        String startDate, String startTime, String endDate, String endTime,
                        String status, List<String> beneficiaries) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.coordinatorID = coordinatorID;
        this.categoryName = categoryName;
        this.location = location;
        this.startDate = startDate;
        this.startTime = startTime;
        this.endDate = endDate;
        this.endTime = endTime;
        this.status = status;
        this.beneficiaries = beneficiaries;
    }

    // Getters and Setters
    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceID(int serviceId) {this.serviceId = serviceId;}
    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public int getCoordinatorID() {
        return coordinatorID;
    }

    public int getServiceID() {
        return serviceId;
    }
    public void setCategory(int category) {
        this.categoryID = category;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getServiceStatus() {
        return status;
    }

    public void setServiceStatus(String status) {
        this.status = status;
    }

    public List<String> getBeneficiaries() {
        return beneficiaries;
    }

    public void setBeneficiaries(List<String> beneficiaries) {
        this.beneficiaries = beneficiaries;
    }

    public void setCoordinatorID(int coordinatorID) {
        this.coordinatorID = coordinatorID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public String getCategoryName() {
        return categoryName;
    }
}
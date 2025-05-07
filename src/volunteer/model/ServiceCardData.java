package volunteer.model;

import java.io.Serializable;
import java.util.List;


public class ServiceCardData implements Serializable {
    private static final long serialVersionUID = 1L;

    private int serviceID;
    private String serviceName;
    private String categoryName;
    private String location;
    private String startDate;
    private String startTime;
    private String endDate;
    private String endTime;
    private String serviceStatus;
    private List<String> beneficiaries;

    public ServiceCardData(int serviceID, String serviceName, String categoryName, String location,
                           String startDate, String startTime, String endDate, String endTime,
                           String serviceStatus, List<String> beneficiaries) {
        this.serviceID = serviceID;
        this.serviceName = serviceName;
        this.categoryName = categoryName;
        this.location = location;
        this.startDate = startDate;
        this.startTime = startTime;
        this.endDate = endDate;
        this.endTime = endTime;
        this.serviceStatus = serviceStatus;
        this.beneficiaries = beneficiaries;
    }

    public int getServiceID() {
        return serviceID;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getLocation() {
        return location;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    public List<String> getBeneficiaries() {
        return beneficiaries;
    }
}


package coordinator.model;

import java.io.Serializable;

public class CompletionReport implements Serializable {
    private static final long serialVersionUID = 1L;

    private int reportID;
    private int serviceID;
    private int coordinatorID;
    private String serviceStatus;
    private String endDate;
    private String endTime;
    private String feedback;

    public CompletionReport() {}

    // Getters
    public int getReportID() {
        return reportID;
    }

    public int getServiceID() {
        return serviceID;
    }

    public int getCoordinatorID() {
        return coordinatorID;
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getFeedback() {
        return feedback;
    }

    // Setters
    public void setReportID(int reportID) {
        this.reportID = reportID;
    }

    public void setServiceID(int serviceID) {
        this.serviceID = serviceID;
    }

    public void setCoordinatorID(int coordinatorID) {
        this.coordinatorID = coordinatorID;
    }

    public void setServiceStatus(String serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}


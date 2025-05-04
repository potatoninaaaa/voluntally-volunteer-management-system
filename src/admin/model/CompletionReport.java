package admin.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;

public class CompletionReport implements Serializable {
    private final int reportID;
    private final String serviceName;
    private final String coordinatorName;
    private final String serviceStatus;
    private final Date  endDate;
    private final Time  endTime;
    private final String feedback;

    public CompletionReport(int reportID,
                            String serviceName,
                            String coordinatorName,
                            String serviceStatus,
                            Date endDate,
                            Time endTime,
                            String feedback) {
        this.reportID        = reportID;
        this.serviceName     = serviceName;
        this.coordinatorName = coordinatorName;
        this.serviceStatus   = serviceStatus;
        this.endDate         = endDate;
        this.endTime         = endTime;
        this.feedback        = feedback;
    }
    public int    getReportID()        { return reportID; }
    public String getServiceName()     { return serviceName; }
    public String getCoordinatorName() { return coordinatorName; }
    public String getServiceStatus()   { return serviceStatus; }
    public Date   getEndDate()         { return endDate; }
    public Time   getEndTime()         { return endTime; }
    public String getFeedback()        { return feedback; }
}
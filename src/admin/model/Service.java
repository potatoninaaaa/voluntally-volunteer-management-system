package admin.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;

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

    // Constructor
    public Service(int serviceID, String serviceName, String categoryName,
                   int categoryID, int coordinatorID, String location,
                   Date startDate, Timestamp startTime, Date endDate,
                   Timestamp endTime, String serviceStatus) {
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
        this.volunteerCount = 0;
    }

    // Getters
    public int getServiceID() { return serviceID; }
    public String getServiceName() { return serviceName; }
    public String getCategoryName() { return categoryName; }
    public int getCategoryID() { return categoryID; }
    public int getCoordinatorID() { return coordinatorID; }
    public String getLocation() { return location; }
    public Date getStartDate() { return startDate; }
    public Timestamp getStartTime() { return startTime; }
    public Date getEndDate() { return endDate; }
    public Timestamp getEndTime() { return endTime; }
    public String getServiceStatus() { return serviceStatus; }
    public int getVolunteerCount() { return volunteerCount; }

    public void setVolunteerCount(int count) {
        this.volunteerCount = count;
    }

    public String getServiceDuration() {
        if (startDate == null || endDate == null || startTime == null || endTime == null) {
            return "N/A";
        }

        LocalDateTime start = LocalDateTime.of(
                startDate.toLocalDate(),
                startTime.toLocalDateTime().toLocalTime()
        );
        LocalDateTime end = LocalDateTime.of(
                endDate.toLocalDate(),
                endTime.toLocalDateTime().toLocalTime()
        );

        Duration duration = Duration.between(start, end);

        long days = duration.toDays();
        long hours = duration.toHours() % 24;
        long minutes = duration.toMinutes() % 60;

        if (days > 0) {
            return String.format("%d days %d hrs", days, hours);
        } else if (hours > 0) {
            return String.format("%d hrs %d min", hours, minutes);
        } else {
            return String.format("%d min", minutes);
        }
    }
}
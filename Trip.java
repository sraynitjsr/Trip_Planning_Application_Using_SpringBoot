import java.time.LocalDate;

public class Trip {

    private int tripId;
    private String destination;
    private String source;
    private LocalDate startDate;
    private LocalDate endDate;
    private double budget;
    private String travelMode;
    private String status;

    public Trip(int tripId, String source, String destination,
                LocalDate startDate, LocalDate endDate,
                double budget, String travelMode) {

        this.tripId = tripId;
        this.source = source;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.travelMode = travelMode;
        this.status = "PLANNED";
    }

    public int getTripId() {
        return tripId;
    }

    public String getDestination() {
        return destination;
    }

    public String getSource() {
        return source;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getBudget() {
        return budget;
    }

    public String getTravelMode() {
        return travelMode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "\nTrip ID: " + tripId +
                "\nSource: " + source +
                "\nDestination: " + destination +
                "\nStart Date: " + startDate +
                "\nEnd Date: " + endDate +
                "\nBudget: Rs." + budget +
                "\nTravel Mode: " + travelMode +
                "\nStatus: " + status +
                "\n-----------------------------";
    }
}

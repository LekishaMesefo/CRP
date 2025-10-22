package Package;

public class ProblemRecord {
    private int id;
    private String problemDescription;
    private String venue;
    private String reporterName;
    private String reporterEmail;
    private String createdAt;
    private String reportedTo;
    private String status;
    private String steps;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getProblemDescription() { return problemDescription; }
    public void setProblemDescription(String problemDescription) { this.problemDescription = problemDescription; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }

    public String getReporterEmail() { return reporterEmail; }
    public void setReporterEmail(String reporterEmail) { this.reporterEmail = reporterEmail; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getReportedTo() { return reportedTo; }
    public void setReportedTo(String reportedTo) { this.reportedTo = reportedTo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }
}

import java.time.LocalDate;

public class Project {
    private int projectCode;
    private String name;
    private String description;
    private int hours;
    private Proposer proposer;
    private String status = "בבדיקה";
    private LocalDate creationDate;

    public Project(int projectCode, String name,
                   String description, int hours,
                   Proposer proposer, LocalDate creationDate) {
        this.projectCode = projectCode;
        this.name = name;
        this.description = description;
        this.hours = hours;
        this.proposer = proposer;
        this.creationDate = creationDate;
    }

    public int getProjectCode() {
        return projectCode;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getHours() {
        return hours;
    }

    public Proposer getProposer() {
        return proposer;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public String[] getStudentIds() {
        return null;
    }

    public String getSupervisor() {
        return null;
    }
}
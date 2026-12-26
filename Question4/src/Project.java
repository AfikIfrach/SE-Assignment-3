import java.time.LocalDate;

public class Project {
    private int projectCode;
    private String name;
    private String description;
    private int hours;
    private Proposer proposer;
    private String status = "בבדיקה";

    public Project(int projectCode, String name, String description,
                   int hours, Proposer proposer) {
        this.projectCode = projectCode;
        this.name = name;
        this.description = description;
        this.hours = hours;
        this.proposer = proposer;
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
        return null;
    }
}
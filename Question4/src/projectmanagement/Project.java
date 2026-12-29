package projectmanagement;

import java.time.LocalDate;

public class Project {
    private int projectCode;
    private String name;
    private String description;
    private int hours;
    private Proposer proposer;
    private LocalDate creationDate;
    private String status = "בבדיקה";
    private String[] studentIds;
    private String supervisor;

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

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public String getStatus() {
        return status;
    }

    public String[] getStudentIds() {
        return studentIds == null ? null : studentIds.clone();
    }

    public String getSupervisor() {
        return supervisor;
    }

     void approve() {
        if (status.equals("בבדיקה")) {
            status = "מאושר";
        }
    }

    void registerTeam(String[] studentIds, String supervisor) {
        this.studentIds = studentIds.clone();
        this.supervisor = supervisor;
        this.status = "בביצוע";
    }

    void assignSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }
}
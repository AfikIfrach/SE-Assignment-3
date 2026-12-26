public class Project {
    private int projectCode;
    private String name;
    private String description;
    private int hours;

    public Project(int projectCode, String name, String description,
                   int hours) {
        this.projectCode = projectCode;
        this.name = name;
        this.description = description;
        this.hours = hours;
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
        return null;
    }
}
import java.util.ArrayList;
import java.time.LocalDate;

public class ProjectManager {
    private int nextProjectCode = 1;
    private ArrayList<Project> projects = new ArrayList<>();

    public ProjectManager() {
    }

    public ProjectManager(LocalDate creationDate) {
    }

    public int addProject(String projectName, String projectDescription,
                          int projectHours, Proposer proposer,
                          boolean registered, boolean identified){
        int projectCode = nextProjectCode++;
        Project project = new Project(projectCode, projectName,
                projectDescription, projectHours, proposer);
        projects.add(project);

        return projectCode;
    }

    public Project getProjectByCode(int projectCode) {
        for (Project project : projects) {
            if (project.getProjectCode() == projectCode) {
                return project;
            }
        }
        return null;
    }
}

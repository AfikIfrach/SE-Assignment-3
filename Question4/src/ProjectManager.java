import java.util.ArrayList;
import java.time.LocalDate;

public class ProjectManager {
    private int nextProjectCode = 1;
    private ArrayList<Project> projects = new ArrayList<>();
    private LocalDate fixedDate;

    public ProjectManager() {
        this.fixedDate = null;
    }

    public ProjectManager(LocalDate creationDate) {
        this.fixedDate = creationDate;
    }

    public int addProject(String projectName,
                          String projectDescription,
                          int projectHours,
                          Proposer proposer,
                          boolean registered,
                          boolean identified) {

        if (!registered || !identified) {
            return 0;
        }

        if (projectHours < 200 || projectHours > 300) {
            return 0;
        }

        int projectCode = nextProjectCode++;

        LocalDate creationDate;

        if (fixedDate == null) {
            creationDate = LocalDate.now();
        } else {
            creationDate = fixedDate;
        }

        Project project = new Project(projectCode, projectName,
                projectDescription, projectHours, proposer, creationDate);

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

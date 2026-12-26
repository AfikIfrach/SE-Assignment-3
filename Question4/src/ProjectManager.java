import java.util.ArrayList;

public class ProjectManager {
    private int nextProjectCode = 1;
    private ArrayList<Project> projects = new ArrayList<>();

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

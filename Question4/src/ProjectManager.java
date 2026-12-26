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

        if (isInvalidText(projectName) ||
                isInvalidText(projectDescription)) {
            return 0;
        }

        if (proposer == null ||
                isInvalidText(proposer.getFirstName()) ||
                isInvalidText(proposer.getLastName()) ||
                isInvalidText(proposer.getEmail()) ||
                isInvalidText(proposer.getPhone())) {
            return 0;
        }

        LocalDate creationDate;

        if (fixedDate == null) {
            creationDate = LocalDate.now();
        } else {
            creationDate = fixedDate;
        }

        for (Project project : projects) {
            if (project.getName().strip().equals(projectName.strip()) &&
                    project.getCreationDate().getYear() ==
                            creationDate.getYear()) {
                return 0;
            }
        }

        int projectCode = nextProjectCode++;

        Project project = new Project(projectCode, projectName,
                projectDescription, projectHours, proposer, creationDate);

        projects.add(project);

        return projectCode;
    }

    private boolean isInvalidText(String text) {
        return text == null || text.isBlank();
    }

    public Project getProjectByCode(int projectCode) {
        for (Project project : projects) {
            if (project.getProjectCode() == projectCode) {
                return project;
            }
        }
        return null;
    }

    public void setCurrentDate(LocalDate date) {
        this.fixedDate = date;
    }

    public int getProjectCount() {
        return projects.size();
    }

    public void approveProject(int projectCode) {
    }

    public void addRegisteredStudent(String studentId) {
    }

    public int registerTeam(int projectCode,
                            String requestingStudentId,
                            boolean identified,
                            String[] studentIds,
                            String supervisor) {
        return 0;
    }
}
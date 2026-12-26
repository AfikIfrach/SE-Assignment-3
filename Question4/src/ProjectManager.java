import java.util.ArrayList;
import java.time.LocalDate;

public class ProjectManager {
    private int nextProjectCode = 1;
    private ArrayList<Project> projects = new ArrayList<>();
    private LocalDate fixedDate;
    private int nextAccessCode = 1;
    private ArrayList<String> registeredStudents = new ArrayList<>();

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
        Project project = getProjectByCode(projectCode);

        if (project != null) {
            project.approve();
        }
    }

    public void addRegisteredStudent(String studentId) {
        registeredStudents.add(studentId);
    }

    public int registerTeam(int projectCode,
                            String requestingStudentId,
                            boolean identified,
                            String[] studentIds,
                            String supervisor) {

        if (!identified ||
                !registeredStudents.contains(requestingStudentId)) {
            return 0;
        }

        if (studentIds == null || studentIds.length != 2) {
            return 0;
        }

        if (isInvalidText(studentIds[0]) ||
                isInvalidText(studentIds[1])) {
            return 0;
        }

        if (studentIds[0].equals(studentIds[1])) {
            return 0;
        }

        for (String studentId : studentIds) {
            if (!registeredStudents.contains(studentId)) {
                return 0;
            }
        }

        if (!studentIds[0].equals(requestingStudentId) &&
                !studentIds[1].equals(requestingStudentId)) {
            return 0;
        }

        if (isInvalidText(supervisor)) {
            return 0;
        }

        Project project = getProjectByCode(projectCode);

        project.registerTeam(studentIds, supervisor);

        return nextAccessCode++;
    }

    public void assignSupervisor(int projectCode, String supervisor) {
    }

    public String getLastRejectionReason() {
        return "";
    }
}
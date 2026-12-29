package bridgeProject;

import acptTests.auxiliary.DBRegisteredProjectInfo;
import acptTests.auxiliary.DBSuggestedProjectInfo;
import projectmanagement.ProjectManager;
import projectmanagement.Proposer;

import java.util.HashMap;

public class RealBridge implements BridgeProject {

    private final ProjectManager manager = new ProjectManager();
    private final HashMap<String, String> users = new HashMap<>();
    private final HashMap<String, String> students = new HashMap<>();
    private final HashMap<String, String> studentIds;
    private final boolean approveForTests;

    public RealBridge(HashMap<String, String> studentIds,
                      boolean approveForTests) {
        this.studentIds = studentIds;
        this.approveForTests = approveForTests;
    }

    @Override
    public void registerNewTechnicalAdviser(String user, String password) {
        if (user != null && password != null) {
            users.put(user, password);
        }
    }

    @Override
    public void addNewStudent(String user, String password) {
        if (user != null && password != null) {
            users.put(user, password);
            students.put(user, password);

            String studentId = studentIds.get(user);

            if (studentId != null) {
                manager.addRegisteredStudent(studentId);
            }
        }
    }

    @Override
    public int addNewProject(String user, String pass,
                             DBSuggestedProjectInfo suggestedProject) {

        if (suggestedProject == null) {
            return 0;
        }

        boolean registered = users.containsKey(user);
        boolean identified = registered && pass != null
                && pass.equals(users.get(user));

        Proposer proposer = new Proposer(
                suggestedProject.firstName,
                suggestedProject.lastName,
                suggestedProject.email,
                suggestedProject.phone,
                suggestedProject.organization
        );

        int projectCode = manager.addProject(
                suggestedProject.projectName,
                suggestedProject.description,
                suggestedProject.numberOfHours,
                proposer,
                registered,
                identified
        );

        if (projectCode > 0 && approveForTests) {
            manager.approveProject(projectCode);
        }

        return projectCode;
    }

    @Override
    public int registerToProject(String user, String pass,
                                 DBRegisteredProjectInfo registeredProject) {

        if (registeredProject == null ||
                registeredProject.studentList == null) {
            return 0;
        }

        boolean identified = students.containsKey(user)
                && pass != null
                && pass.equals(students.get(user));

        String requestingStudentId = studentIds.get(user);

        String[] team = registeredProject.studentList
                .toArray(new String[0]);

        return manager.registerTeam(
                registeredProject.projectId,
                requestingStudentId,
                identified,
                team,
                registeredProject.academicAdviser
        );
    }
}
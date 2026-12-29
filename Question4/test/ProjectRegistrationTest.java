import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import projectmanagement.Project;
import projectmanagement.ProjectManager;
import projectmanagement.Proposer;

public class ProjectRegistrationTest {

    @Test
    public void testSuccessfulRegistration() {
        // Arrange
        ProjectManager manager = new ProjectManager();

        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Company");

        int projectCode = manager.addProject("Tetris",
                "Game", 250, proposer, true, true);

        manager.approveProject(projectCode);

        manager.addRegisteredStudent("111111111");
        manager.addRegisteredStudent("222222222");

        String[] studentIds = {"111111111", "222222222"};

        // Act
        int accessCode = manager.registerTeam(projectCode,
                "111111111", true, studentIds, "Dr. Cohen");

        Project project = manager.getProjectByCode(projectCode);

        // Assert
        assertTrue(accessCode > 0);
        assertEquals("בביצוע", project.getStatus());
        assertArrayEquals(studentIds, project.getStudentIds());
        assertEquals("Dr. Cohen", project.getSupervisor());
    }

    private ProjectManager createManager() {
        ProjectManager manager = new ProjectManager();

        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Company");

        int code = manager.addProject("Tetris",
                "Game", 250, proposer, true, true);

        manager.approveProject(code);
        manager.addRegisteredStudent("111111111");
        manager.addRegisteredStudent("222222222");
        manager.addRegisteredStudent("333333333");

        return manager;
    }

    @Test
    public void testUnidentifiedStudent() {
        ProjectManager manager = createManager();
        String[] ids = {"111111111", "222222222"};

        int code = manager.registerTeam(1,
                "111111111", false, ids, "Dr. Cohen");

        assertEquals(0, code);
    }

    @Test
    public void testUnregisteredRequestingStudent() {
        ProjectManager manager = createManager();
        String[] ids = {"999999999", "222222222"};

        int code = manager.registerTeam(1,
                "999999999", true, ids, "Dr. Cohen");

        assertEquals(0, code);
    }

    @Test
    public void testRequestingStudentNotInTeam() {
        ProjectManager manager = createManager();
        String[] ids = {"222222222", "333333333"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, "Dr. Cohen");

        assertEquals(0, code);
    }

    @Test
    public void testUnregisteredTeamMember() {
        ProjectManager manager = createManager();
        String[] ids = {"111111111", "999999999"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, "Dr. Cohen");

        assertEquals(0, code);
    }

    @Test
    public void testDuplicateStudentIds() {
        ProjectManager manager = createManager();
        String[] ids = {"111111111", "111111111"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, "Dr. Cohen");

        assertEquals(0, code);
    }

    @Test
    public void testTeamWithOneStudent() {
        ProjectManager manager = createManager();
        String[] ids = {"111111111"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, "Dr. Cohen");

        assertEquals(0, code);
    }

    @Test
    public void testTeamWithThreeStudents() {
        ProjectManager manager = createManager();
        String[] ids = {"111111111", "222222222", "333333333"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, "Dr. Cohen");

        assertEquals(0, code);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    public void testInvalidSupervisor(String supervisor) {
        ProjectManager manager = createManager();
        String[] ids = {"111111111", "222222222"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, supervisor);

        assertEquals(0, code);
    }

    @Test
    public void testNonExistingProject() {
        ProjectManager manager = createManager();
        String[] ids = {"111111111", "222222222"};

        int code = manager.registerTeam(999,
                "111111111", true, ids, "Dr. Cohen");

        assertEquals(0, code);
        assertFalse(manager.getLastRejectionReason().isBlank());
    }

    @Test
    public void testUnapprovedProject() {
        ProjectManager manager = createManager();

        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Company");

        int projectCode = manager.addProject("Sudoku",
                "Game", 250, proposer, true, true);

        String[] ids = {"111111111", "222222222"};

        int code = manager.registerTeam(projectCode,
                "111111111", true, ids, "Dr. Cohen");

        Project project = manager.getProjectByCode(projectCode);

        assertEquals(0, code);
        assertEquals("בבדיקה", project.getStatus());
        assertNull(project.getStudentIds());
        assertFalse(manager.getLastRejectionReason().isBlank());
    }

    @Test
    public void testProjectAlreadyHasTeam() {
        ProjectManager manager = createManager();

        String[] firstTeam = {"111111111", "222222222"};
        String[] secondTeam = {"111111111", "333333333"};

        int firstCode = manager.registerTeam(1,
                "111111111", true, firstTeam, "Dr. Cohen");

        int secondCode = manager.registerTeam(1,
                "111111111", true, secondTeam, "Dr. Cohen");

        Project project = manager.getProjectByCode(1);

        assertTrue(firstCode > 0);
        assertEquals(0, secondCode);
        assertArrayEquals(firstTeam, project.getStudentIds());
        assertEquals("בביצוע", project.getStatus());
        assertFalse(manager.getLastRejectionReason().isBlank());
    }

    @Test
    public void testExistingSupervisorIsPreserved() {
        ProjectManager manager = createManager();
        manager.assignSupervisor(1, "Dr. Cohen");

        String[] ids = {"111111111", "222222222"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, "Dr. Cohen");

        assertTrue(code > 0);
        assertEquals("Dr. Cohen",
                manager.getProjectByCode(1).getSupervisor());
    }

    @Test
    public void testChangingSupervisorIsRejected() {
        ProjectManager manager = createManager();
        manager.assignSupervisor(1, "Dr. Cohen");

        String[] ids = {"111111111", "222222222"};

        int code = manager.registerTeam(1,
                "111111111", true, ids, "Dr. Levi");

        Project project = manager.getProjectByCode(1);

        assertEquals(0, code);
        assertEquals("Dr. Cohen", project.getSupervisor());
        assertEquals("מאושר", project.getStatus());
        assertNull(project.getStudentIds());
        assertFalse(manager.getLastRejectionReason().isBlank());
    }

    @Test
    public void testRejectionReasonAndUnchangedProject() {
        ProjectManager manager = createManager();
        String[] ids = {"111111111", "222222222"};

        int code = manager.registerTeam(1,
                "111111111", false, ids, "Dr. Cohen");

        Project project = manager.getProjectByCode(1);

        assertEquals(0, code);
        assertFalse(manager.getLastRejectionReason().isBlank());
        assertEquals("מאושר", project.getStatus());
        assertNull(project.getStudentIds());
        assertNull(project.getSupervisor());
    }
}
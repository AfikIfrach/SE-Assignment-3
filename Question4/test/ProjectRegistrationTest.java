import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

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
}
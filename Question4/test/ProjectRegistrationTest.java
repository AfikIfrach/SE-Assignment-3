import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
}
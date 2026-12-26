import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class ProjectManagerTest {
    @Test
    public void testAddValidProject(){
        //Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen", "david@example.com",
                "0501234567", "Software Company");
        boolean registered = true;
        boolean identified = true;
        String projectName = "Tetris";
        String projectDescription = "Tetris game";
        int projectHours = 250;

        //Act
        int projectCode = manager.addProject(projectName, projectDescription,
                projectHours, proposer, registered, identified);

        //Assert
        assertTrue(projectCode > 0);
    }

    @Test
    public void testUniqueProjectCodes(){
        //Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen", "david@example.com",
                "0501234567", "Software Company");
        boolean registered = true;
        boolean identified = true;

        String firstProjectName = "Tetris";
        String firstProjectDescription = "Tetris game";
        int firstProjectHours = 250;

        String secondProjectName = "Sudoku";
        String secondProjectDescription = "Sudoku game";
        int secondProjectHours = 250;

        //Act
        int firstProjectCode = manager.addProject(firstProjectName,
                firstProjectDescription, firstProjectHours,
                proposer, registered, identified);

        int secondProjectCode = manager.addProject(secondProjectName,
                secondProjectDescription, secondProjectHours,
                proposer, registered, identified);

        //Assert
        assertTrue(firstProjectCode > 0);
        assertTrue(secondProjectCode > 0);
        assertNotEquals(firstProjectCode, secondProjectCode);
    }

    @Test
    public void testProjectIsSaved() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 250, proposer, true, true);

        // Assert
        assertNotNull(manager.getProjectByCode(projectCode));
    }

    @Test
    public void testProjectDetailsAreSaved() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 250, proposer, true, true);

        Project project = manager.getProjectByCode(projectCode);

        // Assert
        assertEquals("Tetris", project.getName());
        assertEquals("Tetris game", project.getDescription());
        assertEquals(250, project.getHours());
    }

    @Test
    public void testProposerDetailsAreSaved() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 250, proposer, true, true);

        Proposer savedProposer = manager.getProjectByCode(projectCode)
                .getProposer();

        // Assert
        assertNotNull(savedProposer);
        assertEquals("David", savedProposer.getFirstName());
        assertEquals("Cohen", savedProposer.getLastName());
        assertEquals("david@example.com", savedProposer.getEmail());
        assertEquals("0501234567", savedProposer.getPhone());
        assertEquals("Software Company", savedProposer.getOrganization());
    }

    @Test
    public void testInitialProjectStatus() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 250, proposer, true, true);

        Project project = manager.getProjectByCode(projectCode);

        // Assert
        assertEquals("בבדיקה", project.getStatus());
    }

    @Test
    public void testProjectCreationDate() {
        // Arrange
        LocalDate creationDate = LocalDate.of(2026, 12, 26);
        ProjectManager manager = new ProjectManager(creationDate);

        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 250, proposer, true, true);

        Project project = manager.getProjectByCode(projectCode);

        // Assert
        assertEquals(creationDate, project.getCreationDate());
    }

    @Test
    public void testUnregisteredUserCannotAddProject() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 250, proposer, false, true);

        // Assert
        assertEquals(0, projectCode);
    }

    @Test
    public void testUnidentifiedUserCannotAddProject() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 250, proposer, true, false);

        // Assert
        assertEquals(0, projectCode);
    }

    @Test
    public void testHoursBelowMinimum() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 199, proposer, true, true);

        // Assert
        assertEquals(0, projectCode);
    }

    @Test
    public void testMinimumHours() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 200, proposer, true, true);

        // Assert
        assertTrue(projectCode > 0);
    }

    @Test
    public void testMaximumHours() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 300, proposer, true, true);

        // Assert
        assertTrue(projectCode > 0);
    }

    @Test
    public void testHoursAboveMaximum() {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int projectCode = manager.addProject("Tetris",
                "Tetris game", 301, proposer, true, true);

        // Assert
        assertEquals(0, projectCode);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    public void testInvalidProjectDetails(String invalidValue) {
        // Arrange
        ProjectManager manager = new ProjectManager();
        Proposer proposer = new Proposer("David", "Cohen",
                "david@example.com", "0501234567", "Software Company");

        // Act
        int firstCode = manager.addProject(invalidValue,
                "Tetris game", 250, proposer, true, true);

        int secondCode = manager.addProject("Tetris",
                invalidValue, 250, proposer, true, true);

        // Assert
        assertEquals(0, firstCode);
        assertEquals(0, secondCode);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    public void testInvalidProposerDetails(String invalidValue) {
        // Arrange
        ProjectManager manager = new ProjectManager();

        Proposer[] proposers = {
                new Proposer(invalidValue, "Cohen",
                        "david@example.com", "0501234567", "Company"),

                new Proposer("David", invalidValue,
                        "david@example.com", "0501234567", "Company"),

                new Proposer("David", "Cohen",
                        invalidValue, "0501234567", "Company"),

                new Proposer("David", "Cohen",
                        "david@example.com", invalidValue, "Company")
        };

        // Act and Assert
        for (Proposer proposer : proposers) {
            int projectCode = manager.addProject("Tetris",
                    "Tetris game", 250, proposer, true, true);

            assertEquals(0, projectCode);
        }
    }
}

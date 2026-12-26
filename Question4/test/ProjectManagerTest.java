import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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
}

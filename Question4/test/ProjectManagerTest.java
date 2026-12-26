import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}

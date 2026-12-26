public class ProjectManager {
    private int nextProjectCode = 1;

    public int addProject(String projectName, String projectDescription,
                          int projectHours, Proposer proposer,
                          boolean registered, boolean identified){
        return nextProjectCode++;
    }

    public Project getProjectByCode(int projectCode) {
        return null;
    }
}

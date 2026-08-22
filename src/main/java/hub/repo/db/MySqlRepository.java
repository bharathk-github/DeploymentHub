package hub.repo.db;

public class MySqlRepository implements DeploymentRepository {
    @Override
    public void saveToDb() {
        System.out.println("Saving to MySQL database...");
    }
}

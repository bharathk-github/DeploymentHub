package hub.repo.db;

public class PostgresSqlRepo implements DeploymentRepository {
    @Override
    public void saveToDb() {
        System.out.println("Saving to PostgreSQL database...");
    }
}

package hub.repo.db;

public class DbRepoFactory {

    public static DeploymentRepository getDbRepository(DbRepoType repoType){
        return switch (repoType) {
            case MYSQL -> new MySqlRepository();
            case POSTGRESQL -> new PostgresSqlRepo();
            default ->
                throw new IllegalArgumentException("Unsupported repository type: " + repoType);
        };
    }
}

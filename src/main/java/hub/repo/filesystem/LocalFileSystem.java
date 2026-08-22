package hub.repo.filesystem;

public class LocalFileSystem implements DeploymentFileSystemRepository{
    @Override
    public void saveToFilesystem() {
        System.out.println("Saving to local filesystem");
    }
}

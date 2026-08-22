package hub.repo.filesystem;

public class S3FileSystem implements DeploymentFileSystemRepository{
    @Override
    public void saveToFilesystem() {
        System.out.println("Saving to S3 File System");
    }
}

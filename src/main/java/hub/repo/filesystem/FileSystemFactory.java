package hub.repo.filesystem;

public class FileSystemFactory {

    public static DeploymentFileSystemRepository getDeploymentFileSystemRepository(FileSystemRepoType fileSystemRepoType) {
        return switch (fileSystemRepoType) {
            case LOCAL -> new LocalFileSystem();
            case S3 -> new S3FileSystem();
        };
    }
}

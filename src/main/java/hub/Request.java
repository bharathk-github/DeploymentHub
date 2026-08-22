package hub;

import hub.notification.NotificationType;
import hub.repo.db.DbRepoType;
import hub.repo.filesystem.FileSystemRepoType;
import hub.reporttype.ReportType;

public class Request {

    private final ReportType reportType;
    private final DbRepoType dbRepoType;
    private final NotificationType notificationType;
    private final FileSystemRepoType fileSystemRepoType;

    public Request(
        ReportType reportType, DbRepoType dbRepoType,
        NotificationType notificationType, FileSystemRepoType fileSystemRepoType)
    {
        this.dbRepoType = dbRepoType;
        this.fileSystemRepoType = fileSystemRepoType;
        this.notificationType = notificationType;
        this.reportType = reportType;
    }

    public ReportType getReportType() {
        return reportType;
    }

    public DbRepoType getDbRepoType() {
        return dbRepoType;
    }

    public NotificationType getNotificationType() {
        return notificationType;
    }

    public FileSystemRepoType getFileSystemRepoType() {
        return fileSystemRepoType;
    }

}

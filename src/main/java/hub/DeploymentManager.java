package hub;


import hub.deployment.state.CompletableState;
import hub.notification.Notification;
import hub.notification.NotificationFactory;
import hub.repo.db.DbRepoFactory;
import hub.repo.db.DeploymentRepository;
import hub.repo.filesystem.DeploymentFileSystemRepository;
import hub.repo.filesystem.FileSystemFactory;
import hub.reporttype.Report;
import hub.reporttype.ReportFactory;

public class DeploymentManager {


    public void deploy(Request request) {
        DeploymentRepository dbRepo =  DbRepoFactory.getDbRepository(request.getDbRepoType());
        Notification notification = NotificationFactory.getNotification(request.getNotificationType());
        DeploymentFileSystemRepository fileRepo = FileSystemFactory.getDeploymentFileSystemRepository(request.getFileSystemRepoType());
        Report report = ReportFactory.getReport(request.getReportType());

        DeploymentExecutor executor = new DeploymentExecutor(request);
        executor.deploy();
        dbRepo.saveToDb();
        notification.notifyUser();
        fileRepo.saveToFilesystem();
        report.extractReport();
    }

    public void deploy(RetryDeploymentRequest request) {
        Deployment deployment = request.getPreviousDeployment();
        if(deployment.getState() instanceof CompletableState){
            deploy(deployment.getRequest());
        }
    }
}

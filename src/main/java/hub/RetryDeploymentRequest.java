package hub;

import java.util.UUID;

public class RetryDeploymentRequest extends Request {

    public Deployment getPreviousDeployment() {
        return previousDeployment;
    }

    private final Deployment previousDeployment;

    public RetryDeploymentRequest(Deployment previousDeployment) {
        super(
            previousDeployment.getRequest().getReportType(), previousDeployment.getRequest()
                                                                               .getDbRepoType(), previousDeployment.getRequest()
                                                                                                                   .getNotificationType(), previousDeployment.getRequest()
                                                                                                                                                             .getFileSystemRepoType());

        this.previousDeployment = previousDeployment;
    }



//    This will have a deployment-id as input that will be rerun in the request
}

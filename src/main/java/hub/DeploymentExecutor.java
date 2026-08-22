package hub;

public class DeploymentExecutor {
    private final Deployment deployment;

    public DeploymentExecutor(Request request) {
        this.deployment = new Deployment(request);
    }

    public void deploy()
    {

//         deployment logic goes here
    }
}

package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class RunningState implements DeploymentState{
    @Override
    public void markSuccess() {

    }

    @Override
    public void markRunning() throws InvalidStateTransitionException {
        throw new InvalidStateTransitionException("Deployment is already running.");

    }

    @Override
    public void markFailure() {

    }

    @Override
    public void markCancel()  {

    }
}

package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class SuccessState implements DeploymentState {
    @Override
    public void markSuccess()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already successfully completed");
    }

    @Override
    public void markRunning()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already successfully completed");
    }

    @Override
    public void markFailure()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already successfully completed");
    }

    @Override
    public void markCancel()
    {

    }
}

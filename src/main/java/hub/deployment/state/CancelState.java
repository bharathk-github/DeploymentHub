package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class CancelState implements DeploymentState{
    @Override
    public void markSuccess()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already cancelled");
    }

    @Override
    public void markRunning()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already cancelled");

    }

    @Override
    public void markFailure()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already cancelled");

    }

    @Override
    public void markCancel()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already cancelled");
    }
}

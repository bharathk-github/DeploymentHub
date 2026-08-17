package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class FailureState implements DeploymentState {
    @Override
    public void markSuccess()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already failed. Cannot mark as success.");
    }

    @Override
    public void markRunning()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already failed. Cannot mark as running.");
    }

    @Override
    public void markFailure()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Deployment is already failed. Cannot mark as failure.");
    }

    @Override
    public void markCancel()
    {

    }
}

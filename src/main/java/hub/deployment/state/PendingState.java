package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class PendingState implements DeploymentState{

    @Override
    public void markSuccess()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Cannot mark a pending state to success");
    }

    @Override
    public void markRunning() {

    }

    @Override
    public void markFailure()
    throws InvalidStateTransitionException
    {
        throw new InvalidStateTransitionException("Cannot mark a pending state to failure");

    }

    @Override
    public void markCancel() {

    }
}

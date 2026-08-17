package hub.deployment.state;

import hub.InvalidStateTransitionException;

public interface DeploymentState {

    public void markSuccess()
    throws InvalidStateTransitionException;

    public void markRunning()
    throws InvalidStateTransitionException;

    public void markFailure()
    throws InvalidStateTransitionException;

    public void markCancel()
    throws InvalidStateTransitionException;


}

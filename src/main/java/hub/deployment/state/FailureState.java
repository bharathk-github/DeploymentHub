package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class FailureState extends CompletableState implements DeploymentState {

    public CancelState transition(States state)
    throws InvalidStateTransitionException
    {
        if (!state.equals(States.CANCEL))
            throw new InvalidStateTransitionException("Cannot transition to CANCEL state");

        return new CancelState();
    }
}

package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class SuccessState extends CompletableState implements DeploymentState {

    public CancelState transition(States state)
    throws InvalidStateTransitionException
    {
        if (!state.equals(States.CANCEL))
            throw new InvalidStateTransitionException("Can transition only to cancel state");

        return new CancelState();
    }

}

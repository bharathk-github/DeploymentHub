package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class CancelState extends CompletableState implements DeploymentState {

    public States getState(){
        return  States.CANCEL;
    }

    public CancelState transition(States state)
    throws InvalidStateTransitionException
    {
        if (!state.equals(States.CANCEL))
            throw new InvalidStateTransitionException("Cannot change from cancelled state");

        return this;
    }

}

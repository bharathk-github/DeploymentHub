package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class FailureState extends CompletableState implements DeploymentState {

    public FailureState transition(States state)
    throws InvalidStateTransitionException
    {
        if(state == States.FAILURE)
            return this;

        throw new InvalidStateTransitionException("Deployment failed already.");
    }
}

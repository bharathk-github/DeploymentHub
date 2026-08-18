package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class SuccessState extends CompletableState implements DeploymentState {

    public SuccessState transition(States state)
    throws InvalidStateTransitionException
    {
        if(state == States.SUCCESS)
            return this;

        throw new InvalidStateTransitionException("Deployment completed successfully.");
    }

}

package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class PendingState implements DeploymentState{

    public DeploymentState transition(States state)
    throws InvalidStateTransitionException
    {
        if (state.equals(States.RUNNING))
            return new RunningState();

        if( state.equals(States.CANCEL))
            return new CancelState();

        throw new InvalidStateTransitionException("Can transition only to RUNNING or CANCEL state.");

    }

}

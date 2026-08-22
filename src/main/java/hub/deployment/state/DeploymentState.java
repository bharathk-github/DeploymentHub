package hub.deployment.state;

import hub.InvalidStateTransitionException;

public interface DeploymentState {

    public enum States {
        PENDING,
        SUCCESS,
        FAILURE,
        CANCEL,
        RUNNING
    }

    public States getState();

    public DeploymentState transition(States state) throws InvalidStateTransitionException;

}

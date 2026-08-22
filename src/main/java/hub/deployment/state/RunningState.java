package hub.deployment.state;

import hub.InvalidStateTransitionException;

public class RunningState implements DeploymentState{

    public States getState(){
        return  States.RUNNING;
    }

    public CompletableState transition(States currentState)
    throws InvalidStateTransitionException
    {
        if(currentState.equals(States.SUCCESS)) {
            return new SuccessState();
        }
        else if(currentState.equals(States.FAILURE)) {
            return new FailureState();
        }
        else if (currentState.equals(States.CANCEL)) {
            return new CancelState();
        }
        else {
            throw new InvalidStateTransitionException("Can transition only to SUCCESS/FAILURE/CANCEL");
        }
    }
}

package hub;

import java.util.Random;
import java.util.random.RandomGeneratorFactory;

import hub.deployment.state.DeploymentState;
import hub.deployment.state.PendingState;

public class Deployment {
    private final long id;
    private DeploymentState state;

    public Deployment(){
        id = Random.from(RandomGeneratorFactory.getDefault().create()).nextLong();
        state = new PendingState();
    }

    public long getId() {
        return id;
    }

    public void markSuccess() throws InvalidStateTransitionException {
        state = state.transition(DeploymentState.States.SUCCESS);
    }

    public void markFailure() throws InvalidStateTransitionException {
        state = state.transition(DeploymentState.States.FAILURE);
    }

    public void markCancel()
    throws InvalidStateTransitionException
    {
        state = state.transition(DeploymentState.States.CANCEL);
    }

    public void markRunning() throws InvalidStateTransitionException{
        state = state.transition(DeploymentState.States.RUNNING);
    }

    public DeploymentState getState() {
        return state;
    }

}

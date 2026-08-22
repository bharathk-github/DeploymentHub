package hub;

import java.util.Random;
import java.util.UUID;
import java.util.random.RandomGeneratorFactory;

import hub.deployment.state.DeploymentState;
import hub.deployment.state.PendingState;

public class Deployment {
    private final UUID id;
    private DeploymentState state;
    private final Request request;

    public Deployment(Request request){
        id = UUID.randomUUID();
        state = new PendingState();
        this.request = request;
    }

    public UUID getId() {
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

    public Request getRequest() {
        return request;
    }


}

package hub;

import java.util.Random;
import java.util.random.RandomGeneratorFactory;

import hub.deployment.state.CancelState;
import hub.deployment.state.DeploymentState;
import hub.deployment.state.FailureState;
import hub.deployment.state.PendingState;
import hub.deployment.state.RunningState;
import hub.deployment.state.SuccessState;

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
        state.markSuccess();
        state = new SuccessState();
    }

    public void markFailure() throws InvalidStateTransitionException {
        state.markFailure();
        state = new FailureState();
    }

    public void markCancel()
    throws InvalidStateTransitionException
    {
        state.markCancel();
        state = new CancelState();
    }

    public void markRunning() throws InvalidStateTransitionException{
        state.markRunning();
        state = new RunningState();
    }

    public DeploymentState getState() {
        return state;
    }

}

package hub;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import hub.deployment.state.*;
import hub.notification.NotificationType;
import hub.repo.db.DbRepoType;
import hub.repo.filesystem.FileSystemRepoType;
import hub.reporttype.ReportType;

public class DeploymentTest {

    Request request = new Request(ReportType.CSV, DbRepoType.MYSQL, NotificationType.EMAIL,FileSystemRepoType.LOCAL);

    @Test
    public void testThatANewDeploymentIsAlwaysSetToPendingState(){
        Deployment deployment = new Deployment(request);
        Assertions.assertInstanceOf(PendingState.class, deployment.getState());
    }

    @Test
    public void testThatDeploymentCanBeSetToRunningFromPending()
    throws InvalidStateTransitionException
    {
        Deployment deployment = new Deployment(request);
        deployment.markRunning();
        Assertions.assertInstanceOf(RunningState.class, deployment.getState());
    }

    @Test
    public void testThatDeploymentCanBeSetToSuccessFromRunning()
    throws InvalidStateTransitionException
    {
        Deployment deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markSuccess();
        Assertions.assertInstanceOf(SuccessState.class, deployment.getState());
    }

    @Test
    public void testThatDeploymentCanBeSetToFailureFromRunning()
    throws InvalidStateTransitionException
    {
        Deployment deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markFailure();
        Assertions.assertInstanceOf(FailureState.class, deployment.getState());
    }

    @Test
    public void testThatDeploymentCannotBeSetToAnyStateFromCancelled()
    throws InvalidStateTransitionException
    {
        Deployment deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markCancel();
        Assertions.assertThrows(InvalidStateTransitionException.class, deployment::markFailure);
        Assertions.assertInstanceOf(CancelState.class, deployment.getState());
        Assertions.assertThrows(InvalidStateTransitionException.class, deployment::markSuccess);
        Assertions.assertInstanceOf(CancelState.class, deployment.getState());
        Assertions.assertThrows(InvalidStateTransitionException.class,deployment::markRunning);
        Assertions.assertInstanceOf(CancelState.class, deployment.getState());
    }

    @Test
    public void testThatDeploymentCannotBeSetToRunningFromSuccessOrFailureOrCancelStates()
    throws InvalidStateTransitionException
    {
        Deployment deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markSuccess();
        Assertions.assertThrows(InvalidStateTransitionException.class,deployment::markRunning);
        Assertions.assertInstanceOf(SuccessState.class, deployment.getState());

        deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markFailure();
        Assertions.assertThrows(InvalidStateTransitionException.class,deployment::markRunning);
        Assertions.assertInstanceOf(FailureState.class, deployment.getState());

        deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markCancel();
        Assertions.assertThrows(InvalidStateTransitionException.class,deployment::markRunning);
        Assertions.assertInstanceOf(CancelState.class, deployment.getState());

    }

    @Test
    public void testThatSuccessCannotBeChangedToFailureAndViceVersa()
    throws InvalidStateTransitionException
    {
        Deployment deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markSuccess();
        Assertions.assertThrows(
            InvalidStateTransitionException.class, deployment::markFailure);
            Assertions.assertInstanceOf(SuccessState.class, deployment.getState());

        deployment = new Deployment(request);
        deployment.markRunning();
        deployment.markFailure();
        Assertions.assertThrows(InvalidStateTransitionException.class, deployment::markSuccess);
        Assertions.assertInstanceOf(FailureState.class, deployment.getState());
    }

    @Test
    public void testThatCannotMarkPendingStateToSuccessOrFailure(){
        Deployment deployment = new Deployment(request);
        Assertions.assertThrows(InvalidStateTransitionException.class,deployment::markFailure);
        Assertions.assertInstanceOf(PendingState.class, deployment.getState());

        deployment = new Deployment(request);
        Assertions.assertThrows(InvalidStateTransitionException.class, deployment::markSuccess);
        Assertions.assertInstanceOf(PendingState.class, deployment.getState());
    }

    @Test
    public void testThatCanMarkPendingStateToCancel()
    throws InvalidStateTransitionException
    {
        Deployment deployment = new Deployment(request);
        deployment.markCancel();
        Assertions.assertInstanceOf(CancelState.class, deployment.getState());
    }


}

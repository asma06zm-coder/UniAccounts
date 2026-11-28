package state; 
import model.StudentAccount;

//نمط State:حالة "مفعل"
public class ActiveState implements AccountState{

    @Override 
    public String getName() { return "ACTIVE"; }

    @Override 
    public boolean canLogin() { return true; }

    @Override 
    public void activate(StudentAccount account) {
        throw new IllegalStateException("Account is already ACTIVE");
    }

    @Override 
    public void suspend(StudentAccount account) {
        account.setState(new SuspendState());
    }

    @Override 
    public void close(StudentAccount account) {
        account.setState(new ClosedState());
    }
}
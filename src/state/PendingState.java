package state;
import model.StudentAccount;

//نمط state: ينتظر حالة التفعيل 
public class PendingState implements AccountState{
    @Override 
    public String getName() { return "PENDING"; }

    @Override 
    public boolean canLogin() { return false; }

    @Override 
    public void activate(StudentAccount account) {
        account.setState(new ActiveState()); //ينتقل الى ACTIVE
    }
    @Override 
    public void suspend(StudentAccount account) {
        throw new IllegalStateException("Cannot suspend a PENDING account");
    }
    @Override 
    public void close(StudentAccount account) {
        account.setState(new ClosedState());
    }

}
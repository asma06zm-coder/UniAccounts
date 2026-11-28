package state;

import model.StudentAccount;

//نمط State: حالة "معلق"
public class SuspendState implements AccountState {

    @Override 
    public String getName() { return "SUSPENDED"; }

    @Override 
    public boolean canLogin() { return false; }

    @Override 
    public void activate(StudentAccount account) {
        account.setState(new ActiveState());  //نرجعو للتفعيل
    }

    @Override 
    public void suspend(StudentAccount account) {
        throw new IllegalStateException("Account is a already SUSPENDED");
    }

    @Override 
    public void close(StudentAccount account) {
        account.setState(new ClosedState());
    }
    
}
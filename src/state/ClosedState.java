package state;

import model.StudentAccount;

//نمط state: حالة "مغلق"
public class ClosedState implements AccountState {

    @Override 
    public String getName() { return "CLOSED"; }

    @Override 
    public boolean canLogin() { return false; }

    @Override 
    public void activate(StudentAccount account) {
        throw new IllegalStateException("Account is CLOSED");
    }

    @Override 
    public void suspend(StudentAccount account) {
        throw new IllegalStateException("Account is CLOSED ");
    }

    @Override 
    public void close(StudentAccount account) {
        throw new IllegalStateException("Account is already CLOSED");
    }
}


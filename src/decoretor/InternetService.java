package decoretor;

public class InternetService extends ServiceDecoretor {

    public InternetService(AccountService wrapped) {
        super(wrapped);
    }

    @Override 
    public String getDescription() {
        return wrapped.getDescription() + " + Internet";
    }

    @Override 
    public int getMonthlyCost(){
        return wrapped.getMonthlyCost() + 800;
    }
}

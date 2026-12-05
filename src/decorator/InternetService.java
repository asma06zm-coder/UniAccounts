package decorator;

public class InternetService extends ServiceDecorator {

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

package decorator;

//نمط Decoretor: الاب المجرد لكل الخدمات, يحمل العنصر الذي يلفه 
public abstract class ServiceDecorator implements AccountService {

    protected final AccountService wrapped;

    public ServiceDecorator(AccountService wrapped) {
        this.wrapped = wrapped;
    }

    @Override 
    public String getDescription() {
        return wrapped.getDescription();
    }

    @Override 
    public int getMonthlyCost() {
        return wrapped.getMonthlyCost();
    }
}
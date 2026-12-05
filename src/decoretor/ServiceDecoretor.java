package decoretor;

//نمط Decoretor: الاب المجرد لكل الخدمات, يحمل العنصر الذي يلفه 
public abstract class ServiceDecoretor implements AccountService {

    protected final AccountService wrapped;

    public ServiceDecoretor(AccountService wrapped) {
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
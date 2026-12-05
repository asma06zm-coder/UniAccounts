package decoretor;

//نمط Decorator: خدمة المطعم 
public class RestaurantService extends ServiceDecoretor {

    public RestaurantService(AccountService wrapped) {
        super(wrapped);
    }

    @Override 
    public String getDescription() {
        return wrapped.getDescription() + " + Restaurant";
    }

    @Override 
    public int getMonthlyCost() {
        return wrapped.getMonthlyCost() + 1500;
    }
}
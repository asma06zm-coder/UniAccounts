package observer;

import model.StudentAccount;
import java.util.ArrayList;
import java.util.List;

//نمط Observer: يحفظ قائمة المراقبين ويعلمهم عند كل حدث
public class AccountEventManager {
     
    private final List<AccountObserver> observers = new ArrayList<>();

    //اشتراك مراقب جديد 
    public void subscribe(AccountObserver observer) {
        observers.add(observer);
    }

    //الغاء الاشتراك 
    public void unsubscribe(AccountObserver observer) {
        observers.remove(observer);
    }

    //اعلام كل المراقبين بالحدث 
    public void notifyObservers(EventType event, StudentAccount account) {
        for (AccountObserver o : observers) {
            o.update(event, account);
        }
    }
    
}

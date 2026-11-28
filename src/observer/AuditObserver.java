package observer;

import model.StudentAccount;
import repository.AuditLogger;

//نمط Observer: مراقب يكتب كل حدث في سجل التدقيق
public class AuditObserver implements AccountObserver {

    @Override 
    public void update(EventType event, StudentAccount account) {
        AuditLogger.getInstance().log(event +" -> account " + account.getId());
    }
}
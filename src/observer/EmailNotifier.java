package observer;

import model.StudentAccount;

//نمط Observer: مراقب يطبع رسالة بريد الطالب 
public class EmailNotifier implements AccountObserver {

    @Override 
    public void update(EventType event, StudentAccount account) {
        System.out.println("[EMAIL] To: " + account.getEmail()
                + " | Dear " + account.getFullName()
                + ", your account event: " + event);
    }
}
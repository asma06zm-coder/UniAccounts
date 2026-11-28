package observer; 

import model.StudentAccount;

//نمط  observer: الواجهة المشتركة لكل المراقبين 
public interface AccountObserver {
    void update(EventType event, StudentAccount account);
}
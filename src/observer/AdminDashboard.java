package observer;

import model.StudentAccount;
import java.util.EnumMap;
import java.util.Map;

//نمط observer: مراقب يعد الاحداث حسب النوع ويطبعها 
public class AdminDashboard implements AccountObserver {

    private final Map<EventType, Integer> counts = new EnumMap<>(EventType.class);
    
    @Override 
    public void update(EventType event, StudentAccount account) {
        counts.put(event, counts.getOrDefault(event, 0) + 1);
    }

    public void print() {
        System.out.println("[DASHBOARD] Events count:");
        for (Map.Entry<EventType, Integer> e : counts.entrySet()) {
            System.out.println(" " + e.getKey() + " = " + e.getValue());
        }
    }
}
package composite;

import java.util.ArrayList;
import java.util.List;

//نمط Composite: عقدة تحتوي اولادا (جامعة, كلية, قسم, فوج)
public class OrgUnit implements UniversityComponent {

    private final String type;    //University / Faculty / Department / Group
    private final String name;
    private final List<UniversityComponent> children = new ArrayList<>();

    public OrgUnit(String type, String name) {
        this.type = type;
        this.name = name;
    }
    public void add(UniversityComponent child) { children.add(child); }
    public void remove(UniversityComponent child) { children.remove(child); }

    @Override 
    public String getName() { return name; }

    //نجمع عدد الحسابات عند كل الاولاد (كل ولد يجيب بنفس الطريقة)
    @Override 
    public int countAccounts() {
        int total = 0;
        for (UniversityComponent c : children) {
            total += c.countAccounts();
        }
        return total;
    }
    @Override 
    public void print(String indent) {
        System.out.println(indent + type + ": " + name + " [" + countAccounts() + " accounts]");
        for (UniversityComponent c : children) {
            c.print(indent + "   ");
        }
    }
    
}

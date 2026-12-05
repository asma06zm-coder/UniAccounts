package composite;

import model.StudentAccount;

//نمط Composite; ورقة الشجرة, تمثل حسابا واحدا (دور Leaf)
public class StudentLeaf implements UniversityComponent {

    private final StudentAccount account;

    public StudentLeaf(StudentAccount account) {
        this.account = account;
    }

    @Override 
    public String getName() { return account.getFullName(); }

    @Override 
    public int countAccounts() { return 1; }

    @Override 
    public void print(String indent){
        System.out.println(indent + "- " + account.getFullName() + " (" + account.getId() + ")");
    }
}
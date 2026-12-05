package decorator;

import model.StudentAccount;

//نمط Decorator: الحساب الاساسي بدون خدمات اضافية
public class BasicAccountService implements AccountService {

    private final StudentAccount account;

    public BasicAccountService(StudentAccount account) {
        this.account = account;
    }

    @Override 
    public String getDescription() {
        return "Account " + account.getId() + " (" + account.getFullName() + ")";
    }

    @Override 
    public int getMonthlyCost() {
        return 0; //الحساب الاساسي مجاني
    }
}

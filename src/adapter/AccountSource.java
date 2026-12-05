package adapter;

import model.StudentAccount;
import java.util.List;

//نمط Adapter: الواجهة التي يفهمها نظامنا 
public interface AccountSource {
    List<StudentAccount> fetchAccounts();
}
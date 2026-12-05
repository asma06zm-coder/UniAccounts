package strategy;

import model.StudentAccount;
import java.util.List;

//نمط strategy: الصنف الذي يستعمل الطريقة المختارة
public  class AccountExporter {

    private ExportStrategy strategy;
    
    public AccountExporter(ExportStrategy strategy) {
        this.strategy = strategy;
    }

    //تبديل طريقة التصدير وقت التشغيل 
    public void setStrategy(ExportStrategy strategy) {
        this.strategy = strategy;
    }

    public String export(List<StudentAccount> accounts) {
        return strategy.export(accounts);
    }
}

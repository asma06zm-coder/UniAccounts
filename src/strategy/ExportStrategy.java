package strategy;

import model.StudentAccount;
import java.util.List;

//نمط Strategy: الواجهة المشتركة لكل طرق التصدير 
public interface ExportStrategy {
    String export(List<StudentAccount> accounts);
    
}
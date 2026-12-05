package adapter;

import legacy.LegacyStudentSystem;
import model.StudentAccount;
import repository.AuditLogger;
import java.util.ArrayList; 
import java.util.List;

//نمط Adapter: يحول اسطر النظام القديم الى كائنات StudentAccount
public class LegacyAdapter implements AccountSource {

    //النظام القديم (دور Adaptee), لا نعدل فيه
    private final LegacyStudentSystem legacy;

    public LegacyAdapter(LegacyStudentSystem legacy) {
        this.legacy = legacy;
    }   
    
    @Override 
    public List<StudentAccount> fetchAccounts() {
        List<StudentAccount> result = new ArrayList<>();
        for (String line : legacy.fetchRecords()) {
            try {
                result.add(convert(line));
            } catch (IllegalArgumentException e) {
                //السطر الخاطئ نتجاوزه ونسجله في سجل التدقيق 
                AuditLogger.getInstance().log("Skipped legacy record [" + line + "]: " + e.getMessage());
            }
        }
        return result;
    }

    //تحويل سطر واحد : ID;LASTNAME;FIRSTNAME;EMAIL;LEVEL
    /**
     * @param line
     * @return
     */
    private StudentAccount convert(String line) {
       String[] p = line.split(";");
       if (p.length != 5) {
           throw new IllegalArgumentException("Bad format");
       }
       String id = p[0].trim();
       String lastName = capitalize(p[1]);
       String firstName = capitalize(p[2]);
       String email = p[3].replaceAll("\\s+", ""); //نحذف الفراغات من البريد
       String level = p[4].trim().toUpperCase();

      //نستعمل Builder من Work 1
      return new StudentAccount.Builder(id, firstName + " " + lastName, email)
              .level(level)
              .build();
    }
              
    //توحيد الحروف
    private String capitalize(String s) {
        s = s.trim();
        if (s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }
}
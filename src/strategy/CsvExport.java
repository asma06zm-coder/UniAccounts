package strategy;

import model.StudentAccount;
import java.util.List;

//نمط strategy: تصدير بصيغة csv 
public class CsvExport implements ExportStrategy {

    @Override 
    public String export(List<StudentAccount> accounts) {
        StringBuilder sb = new StringBuilder();
        sb.append("id,name,level,statusّ\n"); //سطر العناوين 
        for (StudentAccount a : accounts) {
            sb.append(a.getId()).append(",")
              .append(a.getFullName()).append(",")
              .append(a.getLevel()).append(",")
              .append(a.getStatus()).append("\n");
        }
        return sb.toString();
    }  
}
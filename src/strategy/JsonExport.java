package strategy;

import java.util.List;
import model.StudentAccount;

//نمط strategy: تصدير بلغة JSON 
public class JsonExport implements ExportStrategy {

    @Override 
    public String export(List<StudentAccount> accounts) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < accounts.size(); i++) {
            StudentAccount a = accounts.get(i);
            sb.append(" {")
              .append("\"id\": \"").append(a.getId()).append("\", ")
              .append("\"name\": \"").append(a.getFullName()).append("\", ")
              .append("\"level\": \"").append(a.getLevel()).append("\", ")
              .append("\"status\": \"").append(a.getStatus()).append("\"")
              .append("}");
            if (i < accounts.size() - 1) sb.append(",");  //فاصلة الا في اخر عنصر 
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}
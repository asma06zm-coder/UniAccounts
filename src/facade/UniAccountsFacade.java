package facade;

import adapter.AccountSource;
import adapter.LegacyAdapter;
import legacy.LegacyStudentSystem;
import model.StudentAccount;
import observer.AccountEventManager;
import observer.AdminDashboard;
import observer.AuditObserver;
import observer.EmailNotifier;
import observer.EventType;
import repository.AccountRepository;
import strategy.AccountExporter;
import strategy.CsvExport;
import strategy.ExportStrategy;
import strategy.JsonExport;

//نمط Facade: واجهة بسيطة تخفي تعقيد النظام عن العميل
public class UniAccountsFacade {

    private final AccountRepository repo = AccountRepository.getInstance();
    private final AccountEventManager events = new AccountEventManager();
    private final AdminDashboard dashboard = new AdminDashboard();

    //نركب المراقبين الثلاثة مرة واحدة هنا
    public UniAccountsFacade() {
        events.subscribe(new AuditObserver());
        events.subscribe(new EmailNotifier());
        events.subscribe(dashboard);
    }

    //تسجيل طالب جديد: Builder, Repository ثم اعلام المراقبين
    public StudentAccount enroll(String id, String name, String email, String level) {
        StudentAccount account = new StudentAccount.Builder(id, name, email)
                .level(level)
                .build();
        repo.add(account);
        events.notifyObservers(EventType.CREATED, account);
        return account;
    }

    public void activate(String id) {
        StudentAccount a = find(id);
        a.activate();
        events.notifyObservers(EventType.ACTIVATED, a);
    }
    
    public void suspend(String id) {
        StudentAccount a = find(id);
        a.suspend();
        events.notifyObservers(EventType.SUSPENDED, a);
    }
    
    public void close(String id) {
        StudentAccount a = find(id);
        a.close();
        events.notifyObservers(EventType.CLOSED, a);
    }

    //استيراد من النظام القديم:Adapter, Repository ثم اعلام المراقبين 
    public int importLegacy() {
        AccountSource source = new LegacyAdapter(new LegacyStudentSystem());
        int imported = 0;
        for (StudentAccount a : source.fetchAccounts()) {
            try {
                repo.add(a);
                events.notifyObservers(EventType.IMPORTED, a);
                imported++;
            } catch (IllegalArgumentException e) {
                System.out.println("Rejected: " + e.getMessage());
            }
        }
        return imported;
    } 

    //تصدير بصيغة "Json" او "csv" 
    public String export (String format) {
        ExportStrategy strategy = format.equalsIgnoreCase("json")
             ? new JsonExport()
             : new CsvExport();
        return new AccountExporter(strategy).export(repo.findAll());
    }

    public int countAccounts() { return repo.count(); }

    public void showDashboard() { dashboard.print(); }

    //البحث عن حساب, ونرمي خطا واضح اذا لم يوجد 
    private StudentAccount find(String id) {
        StudentAccount a = repo.findById(id);
        if (a == null) {
            throw new IllegalArgumentException("Account not found: " + id);
        }
        return a;
    }
}

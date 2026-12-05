import adapter.AccountSource;
import adapter.LegacyAdapter;
import composite.OrgUnit;
import composite.StudentLeaf;
import decoretor.*;
import facade.UniAccountsFacade;
import java.util.List;
import legacy.LegacyStudentSystem;
import model.StudentAccount;
import observer.*;
import prototype.AccountTemplate;
import repository.AccountRepository;
import repository.AuditLogger;
import strategy.*;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {

        // اختبار 1: حساب بسيط (الحقول الإجبارية فقط)
        System.out.println("=== Test 1: simple account ===");
        StudentAccount a1 = new StudentAccount.Builder("2026001", "Aya Mohammmed", "aya@univ.dz")
                .build();
        System.out.println(a1);
        
        // اختبار 2: حساب كامل (كل الحقول)
        System.out.println("\n=== Test 2: full account ===");
        StudentAccount a2 = new StudentAccount.Builder("2026002", "Yacine Ali", "yacine@univ.dz")
                .phone("0565732212")
                .level("L2")
                .major("Informatique")
                .scholarship(true)
                .addCourse("DB")
                .addCourse("Web dev")
                .build();
        System.out.println(a2);

        // اختبار 3: بريد خاطئ (يجب أن يظهر خطأ)
        System.out.println("\n=== Test 3: wrong email ===");
        try {
            new StudentAccount.Builder("2026003", "Leyla Bensalem", "leyla.univ.dz")
            .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // اختبار 4: مستوى خاطئ (يجب أن يظهر خطأ)
        System.out.println("\n=== Test 4: wrong level ===");
        try {
            new StudentAccount.Builder("2026004", "Asma ZM", "asma@univ.dz")
                    .level("L9")
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // اختبار 5: رقم تسجيل فارغ (يجب أن يظهر خطأ)
        System.out.println("\n=== Test 5: empty id ===");
        try {
            new StudentAccount.Builder("", "Ali ZM", "ali@univ.dz").build();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // اختبار 6: نمط Prototype، ننسخ حسابا ونغير الهوية فقط
        System.out.println("\n=== Test 6: clone (Prototype) ===");
        StudentAccount copy = a2.clone();
        copy.setIdentity("2026005", "Maisa Hadj", "maisa@univ.dz");
        copy.addCourse("Networks");   
        System.out.println("Original: " + a2);
        System.out.println("Copy    : " + copy);

        // اختبار 7: نمط Singleton، نفس المستودع في كل مكان
        System.out.println("\n=== Test 7: Singleton ===");
        AccountRepository r1 = AccountRepository.getInstance();
        AccountRepository r2 = AccountRepository.getInstance();
        System.out.println("Same repository? " + (r1 == r2));   // لازم true

        // اختبار 8: المستودع ورفض رقم التسجيل المكرر
        System.out.println("\n=== Test 8: repository ===");
        r1.add(a1);
        r1.add(a2);
        try {
            r1.add(a1);   // نفس الرقم مرة ثانية
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Accounts stored: " + r1.count());   // لازم 2

        // اختبار 9: قالب لدفعة كاملة (نمط Prototype)
        System.out.println("\n=== Test 9: template for a group ===");
        StudentAccount base = new StudentAccount.Builder("TEMPLATE", "Template", "template@univ.dz")
                .level("L2")
                .major("Informatique")
                .addCourse("Algorithms")
                .addCourse("Databases")
                .build();
        AccountTemplate group = new AccountTemplate(base);
        r1.add(group.createAccount("2026006", "Imane Amer", "imane@univ.dz"));
        r1.add(group.createAccount("2026007", "Meryem Ali", "meryem@univ.dz"));
        System.out.println("Total accounts: " + r1.count());      // لازم 4

        // اختبار 10: نمط State، دورة حياة الحساب
        System.out.println("\n=== Test 10: State ===");
        StudentAccount s = new StudentAccount.Builder("2026008", "Test State", "test@univ.dz").build();
        System.out.println("Status: " + s.getStatus() + " | can login: " + s.canLogin());
        s.activate();
        System.out.println("Status: " + s.getStatus() + " | can login: " + s.canLogin());
        s.suspend();
        System.out.println("Status: " + s.getStatus() + " | can login: " + s.canLogin());
        s.activate();
        System.out.println("Status: " + s.getStatus() + " | can login: " + s.canLogin());
        s.close();
        System.out.println("Status: " + s.getStatus() + " | can login: " + s.canLogin());
        try {
            s.activate();   // من CLOSED ممنوع
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // اختبار 11: نمط Observer، ثلاثة مراقبين يتلقون الأحداث
        System.out.println("\n=== Test 11: Observer ===");
        AccountEventManager events = new AccountEventManager();
        AdminDashboard dashboard = new AdminDashboard();
        events.subscribe(new AuditObserver());
        events.subscribe(new EmailNotifier());
        events.subscribe(dashboard);

        StudentAccount o = new StudentAccount.Builder("2026009", "Wala tir", "wala@univ.dz").build();
        events.notifyObservers(EventType.CREATED, o);

        o.activate();
        events.notifyObservers(EventType.ACTIVATED, o);

        o.suspend();
        events.notifyObservers(EventType.SUSPENDED, o);

        o.close();
        events.notifyObservers(EventType.CLOSED, o);

        dashboard.print();

        // اختبار 12: نمط Strategy، تصدير بصيغتين
        System.out.println("\n=== Test 12: Strategy ===");
        List<StudentAccount> all = AccountRepository.getInstance().findAll();

        AccountExporter exporter = new AccountExporter(new CsvExport());
        System.out.println("--- CSV ---");
        System.out.println(exporter.export(all));

        exporter.setStrategy(new JsonExport());   // نبدلو الطريقة
        System.out.println("--- JSON ---");
        System.out.println(exporter.export(all));

        // اختبار 13: نمط Adapter، استيراد الحسابات من النظام القديم
        System.out.println("\n=== Test 13: Adapter ===");
        AccountSource source = new LegacyAdapter(new LegacyStudentSystem());
        int imported = 0, rejected = 0;
        for (StudentAccount a : source.fetchAccounts()) {
            try {
                AccountRepository.getInstance().add(a);
                imported++;
            } catch (IllegalArgumentException e) {
                rejected++;
                System.out.println("Rejected: " + e.getMessage());
            }
        }
        System.out.println("Imported: " + imported + " | Rejected: " + rejected);
                 // اختبار 14: نمط Composite، شجرة الجامعة
        System.out.println("\n=== Test 14: Composite ===");
        List<StudentAccount> everyone = AccountRepository.getInstance().findAll();

        OrgUnit univ = new OrgUnit("University", "UniAccounts University");
        OrgUnit faculty = new OrgUnit("Faculty", "Sciences");
        OrgUnit dept = new OrgUnit("Department", "Informatique");
        OrgUnit groupA = new OrgUnit("Group", "Group A");
        OrgUnit groupB = new OrgUnit("Group", "Group B");

        // نوزعو الحسابات على فوجين
        for (int i = 0; i < everyone.size(); i++) {
            if (i < everyone.size() / 2) {
                groupA.add(new StudentLeaf(everyone.get(i)));
            } else {
                groupB.add(new StudentLeaf(everyone.get(i)));
            }
        }

        dept.add(groupA);
        dept.add(groupB);
        faculty.add(dept);
        univ.add(faculty);

        univ.print("");
        System.out.println("University total: " + univ.countAccounts());
        System.out.println("Group A total: " + groupA.countAccounts());

        // اختبار 15: نمط Decorator، خدمات إضافية بتوليفات مختلفة
        System.out.println("\n=== Test 15: Decorator ===");
        StudentAccount student = new StudentAccount.Builder("2026010", "Hana Ali", "hana@univ.dz").build();

        // طالب أول: المكتبة فقط
        AccountService svc1 = new LibraryService(new BasicAccountService(student));
        System.out.println(svc1.getDescription() + " | cost: " + svc1.getMonthlyCost() + " DA");

        // طالب ثاني: الإنترنت والمطعم والمكتبة
        AccountService svc2 = new LibraryService(
                new RestaurantService(
                        new InternetService(
                              new BasicAccountService(student))));
        System.out.println(svc2.getDescription() + " | cost: " + svc2.getMonthlyCost() + " DA");

        // اختبار 16: نمط Facade، واجهة بسيطة للنظام كله
        System.out.println("\n=== Test 16: Facade ===");
        UniAccountsFacade uni = new UniAccountsFacade();
        uni.enroll("2026011", "Imad ZM", "imad@univ.dz", "L2");
        uni.enroll("2026012", "Mohammed ZM", "mohd@univ.dz", "L1");
        uni.activate("2026011");
        uni.suspend("2026011");
        uni.close("2026012");
        System.out.println("Total accounts: " + uni.countAccounts());
        uni.showDashboard();
        System.out.println(uni.export("csv"));


        // سجل التدقيق
        System.out.println("\n=== Audit log ===");
        AuditLogger.getInstance().getLogs().forEach(System.out::println);
   }
}


package decorator;

//نمط Decorator: الواجهة المشتركة للحساب الاساسي والخدمات
public interface AccountService {
    String getDescription();  //وصف الحساب مع خدماته
    int getMonthlyCost();     //التكلفة الشهرية (DA)
}

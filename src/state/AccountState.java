package state;
import model.StudentAccount;

//نمط State :الواجهة المشتركة لكل حالات الحساب 
public interface AccountState {
    String getName();                  //اسم الحالة
    boolean canLogin();                //خهل يستطيع الدخول
    void activate(StudentAccount account); //تفعيل
    void suspend(StudentAccount account);  //تعليق
    void close(StudentAccount account);    //غلق
}  
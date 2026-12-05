package composite;

//نمط Composite: الواجهة المشتركة للعقدة والورقة
public interface UniversityComponent {
    String getName();
    int countAccounts();  //كم حساب تحتوي؟
    void print(String indent);  //طباعة الشجرة 
}
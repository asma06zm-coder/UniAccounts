package decoretor;

//نمط Decorator: خدمة المكتبة
public class LibraryService extends ServiceDecoretor {
     
   public LibraryService(AccountService wrapped) {
       super(wrapped);
   }

   @Override 
   public String getDescription() {
      return wrapped.getDescription() + " + Library";
   }

   @Override 
   public int getMonthlyCost() {
      return wrapped.getMonthlyCost() + 200;
   }
}
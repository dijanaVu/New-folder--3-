package parks;

public class Visitor {
   private static int Id=0;
   private final int id;
   
   public Visitor(){
       Id++;
       id=Id;
   }

    public int getId(){
         return id;
    }
}

package parks;

public class Visitor {
   private static int Id=0;
   private int id;
   
   public Visitor(){
       Id++;
       id=Id;
   }

    public int getId(){
         return id;
    }
}

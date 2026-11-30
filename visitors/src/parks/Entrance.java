package parks;


public class Entrance extends Thread{
    private final Ride ride;
    private int addVisTime;
    
    public Entrance(Ride r,int addVisT){   
        ride=r;
        addVisTime=addVisT;
    }

    public void startEntrance(){
        start();
    }


    @Override
    public void run(){
       try{
           while(!interrupted()){
            
                Visitor v=new Visitor();
                ride.addVisitor(v);
                sleep((long)(addVisTime+Math.random()*2*addVisTime));
           }
       }catch(InterruptedException e){}        
    }

    public void stopEntrance(){
        interrupt();
    }
       
}

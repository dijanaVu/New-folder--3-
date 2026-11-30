package parks;


public class RideManager extends Thread{
    public Ride ride;
    public int remVisTime;

    public RideManager(Ride r,int remVisT){
        ride=r;
        remVisTime=remVisT;
    }
    
    public void startRideManager(){
        start();
    }

    public void run(){
        try{
            while(!interrupted())
             {
                    sleep((long)(remVisTime+Math.random()*2*remVisTime));     
                  //  canvas.repaint();
                    ride.RemoveVisitor();
            }
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }        
    }
    
    public void endRideManager(){
        interrupt();
    }
   
}

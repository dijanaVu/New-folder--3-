package parks;
import java.awt.*;
import java.awt.event.*;



public class Park extends Frame {
    private Canvas canvas=new Canvas(){
       @Override 
        public void paint(Graphics g){
          //  g.setColor(Color.green);
          //  g.fillRect(500,500,getWidth(),getHeight());
            ride.draw(g);
        }
       @Override 
        public void update(Graphics g){
            g.setColor(getBackground()); 
            g.fillRect(0,0,getWidth(),getHeight());  
          
              paint(g);
        }
    };

    private static final int addVisTime=1100;
    private static final int remVisTime=1900;
    private static final int capacity=10;
    private Ride ride=new Ride(canvas,capacity);
    private Entrance entrance=new Entrance(ride,addVisTime);
    private RideManager rideManager=new RideManager(ride,remVisTime);
   

    public Park(){
        super("Park");
        setSize(700,300);
        setVisible(true);
        add(canvas);

        addWindowListener(new WindowAdapter(){
       @Override
       public void windowClosing(WindowEvent d)
       { 
          rideManager.endRideManager(); 
          entrance.stopEntrance();
          dispose();}
       });

       entrance.startEntrance();
       rideManager.startRideManager();
     //  rideManagerGraphics.startRideManager();
    }

    
    public static void main(String[] args) throws Exception {
        new Park();
    }
}

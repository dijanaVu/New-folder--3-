package parks;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;

public class Ride {
    private final Visitor[] visitors;
    private int i=0, first=0,last=0,capacity;

    private final Canvas canvas;

    public Ride(Canvas c,int capacity){
        canvas=c;
        this.capacity=capacity;
        visitors=new Visitor[capacity];
    }

    public synchronized  void addVisitor(Visitor v)throws InterruptedException{
        while(i>=capacity){wait();}
        {
          visitors[first++]=v;
          canvas.repaint();
          first%=capacity;
          i++; 
        }    
    }

    public synchronized Visitor[] getVisitors(){
        Visitor[] visitCopy=visitors.clone();             
        return visitCopy;
    }
   
    public synchronized int numberV(){
        return i;
    }
    
    public Canvas getCanvas(){
        return canvas;
    }

    public void draw(Graphics g){
        Visitor[] visitCopy=getVisitors(); 
       // Graphics g=canvas.getGraphics();
       int w=canvas.getWidth()/15;
       int h=canvas.getHeight()/3;
       canvas.setBackground(Color.lightGray);
      // if(numberV()==0)
        //    g.drawString("Waiting ", w*2, 2*h); 
       for(int j=0;j<visitCopy.length;j++){ 
               
            if(visitCopy[j]!=null){
                g.setColor(Color.blue);
                g.drawRect(w+j*(w+w/5)-w/5,h,w,h);
                g.drawString(""+visitCopy[j].getId(), w+j*(w+w/5), 2*h+h/3);           
            }
            else{
                g.setColor(Color.black);
                g.drawRect(w+j*(w+w/5)-w/5,h,w,h);
            }

        }      
    }

   public synchronized void RemoveVisitor()throws InterruptedException{
        while(i==0){wait();}
        {
            visitors[last++]=null;
            i--;
            last%=capacity;
            canvas.repaint();
            notifyAll();
        }
   }   
}

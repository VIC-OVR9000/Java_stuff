



import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Arc2D;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.Arrays;
import java.lang.Math.*;



  public class ellipse extends JComponent {
	    

	  
	   static ArrayList<Double> xPoints = new ArrayList<Double>();
	   static ArrayList<Double> yPoints = new ArrayList<Double>();
	  
    
    public static void main(String[] args){
	
	
 compute();
 
   
   JFrame frame2 = new JFrame("Draw GeneralPath Demo");
   frame2.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
   frame2.getContentPane().add(new ellipse());
   frame2.pack();
   frame2.setSize(new Dimension(800, 600));
   
   frame2.setLocationRelativeTo(null);  // *** this will center your app ***
   frame2.setVisible(true);
 
   Recurse.EulersMETHOD ();
   
   
	}//ENDOF main
    
    
    
    
    public static void compute(){
    	
    	
    	 
    	for (double theta =0; theta<2*Math.PI; theta+=.01){
        	
      	 double x = 200*Math.cos(theta);
      	
      	 double y = 200*Math.sin(theta);
      
      	
      	xPoints.add(x);
      	yPoints.add(y);
      	
      	
      	String plotX = String.valueOf(x);
      	String plotY = String.valueOf(y);
      	System.out.println(plotX +","+plotY);
      	
      	
    	}//ENDOF for loop  	
    	
    	}//ENDOF compute()




	

		
		
		
		public void paint(Graphics g) {
			
	
	       
	        Graphics2D g2 = (Graphics2D) g;

	        g2.setStroke(new BasicStroke(1.0f));
	        g2.setPaint(Color.GREEN);
	        g2.translate(400, 300);
	        g2.scale(1.0, -1.0);
	        
	 
	        
	   
	        
	        
	        GeneralPath path = new GeneralPath(GeneralPath.WIND_EVEN_ODD,
	            xPoints.size());

	        
			// Adds point to the path by moving to the specified
	        // coordinates.
	        path.moveTo(xPoints.get(0), yPoints.get(0));
	        
	        
	        for (int i = 0; i < xPoints.size()-1; i++) {
	            // Adds a point to the path by drawing a straight
	            // line from the current position to the specified
	            // coordinates.
	            path.lineTo(xPoints.get(i), yPoints.get(i));
	        }
	       
	        //path.closePath();
	        g2.draw(path);






	        
	        // Draw another path, a start
	        g2.setPaint(Color.BLACK);
	        g2.setStroke(new BasicStroke(5.0f));
	        path = new GeneralPath(GeneralPath.WIND_NON_ZERO);
	        path.moveTo(0, 100);
	        path.lineTo(0, -100);	   
	        path.lineTo(0,0);
	        path.lineTo(100,0);
	        path.lineTo(-100,0);
	        //path.closePath();
	        //g2.translate (0, 0);
	        //g2.scale(1.0, -1.0);
	        g2.draw(path);
	        
	        
	        
	        
	     // Draw another path, a start
	        g2.setPaint(Color.BLUE);
	        g2.setStroke(new BasicStroke(5.0f));
	        path = new GeneralPath(GeneralPath.WIND_NON_ZERO);
	        path.moveTo(-250, 250);
	        path.lineTo(250, 250);	   
	        path.lineTo(250,-250);
	        path.lineTo(-250,-250);
	        
	        path.closePath();
	        //g2.translate (0, 0);
	        //g2.scale(1.0, -1.0);
	        g2.draw(path);

	        
	        
	   
	        
	        
	        
		}//ENDOF paint
		
  }//ENDOF Class
	        
	        
	        
	

  
 

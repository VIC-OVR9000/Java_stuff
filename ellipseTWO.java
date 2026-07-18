import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;

public class ellipseTWO {

	public static void main(String[] args) {
		
		
		
		compute();
		
		// TODO Auto-generated method stub

	}//ENDOF main string args
	
	
	static ArrayList<Double> xxPoints = new ArrayList<Double>();
	static ArrayList<Double> yyPoints = new ArrayList<Double>();
	
	
	public static void compute(){
    	
    	
   	 
    	for (double theta =0; theta<2*Math.PI; theta+=.01){
        	
      	 double x = 150*Math.cos(theta);
      	
      	 double y = 150*Math.sin(theta);
      
      	
      	xxPoints.add(x);
      	yyPoints.add(y);
      	
      	
      	String plotX = String.valueOf(x);
      	String plotY = String.valueOf(y);
      	//System.out.println(plotX +","+plotY);
      	
      	
    	}//ENDOF for loop  	
    	
    	}//ENDOF compute()

	
	
	
		
	public static void paintELLIPSE(Graphics g) {
		
		
		compute();
		
	       // sets up graphics for java,awt.Container //
	        Graphics2D g2 = (Graphics2D) g;
	        GeneralPath path = new GeneralPath(GeneralPath.WIND_EVEN_ODD);
	        //Translates points from the corner to the designated origin at (400,325)
	       // g2.translate(400, 325);
	       // g2.scale(1.0, -1.0);
	/* NO nEED TO RESCALE THE MAIN JFRAME DOES THIS ALREADY
	 * class: vector, lines 109-114
	 * 
	 * 
	 * */

	        //////////////////////////
	        ////// DRAWS ELLIPSE//////
	        
	        g2.setStroke(new BasicStroke(2.0f));
	        g2.setPaint(Color.MAGENTA);
	         path = new GeneralPath(GeneralPath.WIND_EVEN_ODD, xxPoints.size());
	         //uses xPoints array size as boundary condition

	        
			// Adds point to the path by moving to the specified
	        // coordinates.
	        path.moveTo(xxPoints.get(0), yyPoints.get(0));
	        
	        
	        for (int i = 0; i < xxPoints.size()-1; i++) {
	            // Adds a point to the path by drawing a straight
	            // line from the current position to the specified
	            // coordinates.
	            path.lineTo(xxPoints.get(i), yyPoints.get(i));
	        }
	       
	        //path.closePath();
	        g2.draw(path);

	        ////////////////////////
	        ///  ENDOF ELLIPSE  ////
	        ////////////////////////
	

	
	}// ENDOF paint

}//ENDOF CLASS

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Arc2D;

public class MATRIX {

	public static void main(String[] args) {	MAT();	}// ENDOF main string args
	
	
	
	

	
	  ///////////////////////////////////////////////
    // compute "3D" matrix/vector 2d projections.//
    ///////////////////////////////////////////////
    
    static ArrayList<Double> matrixX = new ArrayList<Double>();
	static ArrayList<Double> matrixY = new ArrayList<Double>();
	static ArrayList<Double> matrixZ = new ArrayList<Double>();
	
	public static void MAT() {
	
		
		

		double s = 100;// size of square array of points.
		double q = 25;// divisor of each square

for (double h=0;h<=s;h+=q) {
	
	for(double u=0; u<=s;u+=q) {
	
	
	
	for (double x = -s+h+(u); x<=s-h; x+=q) {
			double xx=x;
		matrixX.add(xx);
			
			
		}//endof x's
		
	for (double y = -s+h; y<=s-h; y+=q) {
			double yy =y;
		matrixY.add(yy);
			
		}//endof y's

/*		for (double z =-s-h; z<=s-h; z+=q) {
		double zz=z;
		matrixZ.add(zz);
		
		
		}  //endof z's
*/

	
	System.out.println("");System.out.println("");
	System.out.println("set"+h);
	System.out.println("");System.out.println("");
	
	
						for (int i=0; i<matrixX.size();i++) {
					System.out.println("<" + String.valueOf(matrixX.get(i))+","+String.valueOf(matrixY.get(i)) +">"); 
					//+","+String.valueOf(matrixZ.get(i))+">" );
						//}endof for double array to string
						
					
						}//endof i loop
}//endof h for loop
}//endof u for loop
	
	}//ENDOF MAT
	
	
	
	
	
	public static void paintMatrix(Graphics g) {
		
		MAT();
	       // sets up graphics for java,awt.Container //
	        Graphics2D g2 = (Graphics2D) g;
	        GeneralPath path = new GeneralPath(GeneralPath.WIND_EVEN_ODD);
	        //Translates points from the corner to the designated origin at (400,325)
	       // g2.translate(400, 325);
	       // g2.scale(1.0, -1.0);
	/* NO NEED TO RESCALE THE MAIN JFRAME DOES THIS ALREADY
	 * class: vector, lines 109-114
	 * 
	 * 
	 * */
	        
	        
	        
	        g2.setStroke(new BasicStroke(2.0f));
	        g2.setPaint(Color.MAGENTA);
	        path = new GeneralPath(GeneralPath.WIND_EVEN_ODD, matrixZ.size());
	         //uses xPoints array size as boundary condition

	        //path.moveTo(matrixX.get(0), matrixY.get(0));
	        
	        
	        for (int i = 0; i < matrixX.size(); i++) {
	           
	        	
	        	Shape circle = new Ellipse2D.Double(matrixX.get(i)-15/2, matrixY.get(i)-15/2, 15, 15);
	            g2.draw(circle);
	        						}//endof for loop
	       
	       
	        
	} //ENDOF paintMATRIX
	
}// ENDOF CLASS





import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Arc2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.lang.Math.*;



  public class vector extends JComponent {
	  
  	public vector() {}
	    

	  
	   /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	  
    
    public static void main(String[] args){
	
	
    			//compute();
  
   //JFRAME SCRIPT//
   JFrame frame2 = new JFrame("VECTOR");
   frame2.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
   frame2.getContentPane().add(new vector());
   frame2.pack();
   frame2.setSize(new Dimension(800, 700));
   
   frame2.setLocationRelativeTo(null);  // *** this will center your app ***
   frame2.setVisible(true);
 
 
   
   
	}//ENDOF main string args
    
    /////////////////////////////////////
    // compute ellipse coordinates.//
    /////////////////////////////////////
    
    
    static ArrayList<Double> xPoints = new ArrayList<Double>();
	static ArrayList<Double> yPoints = new ArrayList<Double>();
    
    public static void compute(){
    	
    	
    	 
    	for (double theta =0; theta<2*Math.PI; theta+=.01){
        	
      	 double x = 250*Math.cos(theta);
      	
      	 double y = 250*Math.sin(theta);
      
      	
      	xPoints.add(x);
      	yPoints.add(y);
      	
      	
      	String plotX = String.valueOf(x);
      	String plotY = String.valueOf(y);
      	//System.out.println(plotX +","+plotY);
      	
      	
    	}//ENDOF for loop  	
    	
    	}//ENDOF compute()

    
    
  


		//////////////////////////////////////////////
		//draws border, cross origin, and grid-lines//
		//////////////////////////////////////////////
		public void paint(Graphics g) {
			
	
	       // sets up graphics for java,awt.Container //
	        Graphics2D g2 = (Graphics2D) g;
	        GeneralPath path = new GeneralPath(GeneralPath.WIND_EVEN_ODD);
	        //Translates points from the corner to the designated origin at (400,325)
	        
	        g2.translate(10, 400);
	       
	        g2.scale(55.0, -200.0);
	        
	        //((Graphics2D) g).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	        //((Graphics2D) g).draw(new Line2D.Double(100.5, 100.5, 200.5, 200.5));
	        
	        
	        
	        // CENTER CROSS //
	       
	        g2.setStroke(new BasicStroke(0.009f));
	        g2.setPaint(Color.BLACK);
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
	        
	        
	        
	        
	        // BORDER
	        g2.setPaint(Color.BLUE);
	        g2.setStroke(new BasicStroke(5.0f));
	        path = new GeneralPath(GeneralPath.WIND_NON_ZERO);
	        path.moveTo(-300, 300);
	        path.lineTo(300, 300);	   
	        path.lineTo(300,-300);
	        path.lineTo(-300,-300);
	        
	        path.closePath();
	        //g2.translate (0, 0);
	        //g2.scale(1.0, -1.0);
	        g2.draw(path);

	        
	        // GRID goes to 300 xy, border has been sized to fit.
	        g2.setPaint(Color.BLACK);
	        g2.setStroke(new BasicStroke(0.03f));
	        path = new GeneralPath(GeneralPath.WIND_NON_ZERO);
	        //path.moveTo(-250, -250);
	        for (double grid =-250; grid<=250; grid+=50 ) {
	        	
	        	
	        	//x's
	        	path.moveTo(grid,0 );
	        	path.lineTo(grid,250);
	        	path.moveTo(grid+grid,0 );
	        	path.lineTo(grid+grid,250 );
	        	path.moveTo(grid,0 );
	        	path.lineTo(grid,-250);
	        	path.moveTo(grid+grid,0 );
	        	path.lineTo(grid+grid,-250);
	        	 
	        	 
	        	 
	        	 
	        	//y's
	        	
	        	path.moveTo(0,grid );
	        	path.lineTo(250,grid);
	        	path.moveTo(0,grid+grid );
	        	path.lineTo(250,grid+grid );
	        	path.moveTo(0,grid );
	        	path.lineTo(-250,grid);
	        	path.moveTo(0,grid+grid );
	        	path.lineTo(-250,grid+grid);
	        	
		        g2.draw(path);
		        path.closePath();
	        	
	        	
	        }//ENDOF GRID LOOP
	        

	         /// DRAWS PROGRAMs FROM OTHER CLASSES in PACKAGE
	        
	        //ellipseTWO.paintELLIPSE(g);
	       // MATRIX.paintMatrix(g);
	       Recursive.EULER(g);
			Recursive.EULER22(g);
	        
		}//ENDOF paint
		
		
		
		
		
  }//ENDOF Class
	        
	        
	        
	

  
 

import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;



public class Recursive {

	static ArrayList<Double> f_n = new ArrayList<Double>();

	
	static Graphics2D g3;

 
	public static void main(String[] args) {
		
		
		//EulersMETHODno3();
		//EulersMETHODno4();
		//EulersMETHODno8();
		//EulersMETHODno9();
		//RK4no11();
		//EulerNo11();
		//RK4no12();
		//EulerNo12();
		//ImprovedEulersMETHODno1 ();
		//ImprovedEulersMETHODno3 ();
		//ImprovedEulersMETHODno4 ();
		//ImprovedEulersMETHODno10 ();
		//ImprovedEulersMETHODno11 ();
		
		
		//ImprovedEulersVsEULERno12 ();
		//ImprovedEulersVsEULERno12a ();
		
		
		//RK4_9_2__no1_comparedToNo11 ();
		//RK4_9_2_No3();
		//RK4_9_2_No7();
		//RK4_9_2_No10();
		//RK4_9_2_No11();
		
		//quiz();
		
		//project1();
		//EUproject1 ();
		//RK4_Project1();
		//RK4_Project1_partII();
		
		MIdTerm ();
		
		
	}//ENDOF main
	
	
	static double Y_o = 1.5 ;
	static double h=.02;
	static double v = 1.5;
	static double x0 = 0;
	
	static int steps = (int) ((v-x0)/h);
	
	
static ArrayList<Double> f_n2 = new ArrayList<Double>();
	
	static double Y_o2 = -.5 ;
	static double h2=.0625;
	static double v2 = 20;
	static double x02 = 0;
	
	static int steps2 = (int) ((v2-x02)/h2);
	
	
	/*
	
	public static void EulersMETHODno3 () {
		
		System.out.println(" step size = " +h);

		final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
		
		f_n.add(Y_o);
		
		
		String [] tableHeaders = { "N", "   Y(x) ", " ACTUAL" , " abs.ERROR", " % REL.ERROR" };
		System.out.println(Arrays.toString(tableHeaders));
		
		for (int n = 0; n<=(steps);n++) {
	
			double FN = f_n.get(n);	
			
			//double dy = FN +h*((2*(x0+(n)*h))-3*FN+1)  ;
			double dy = FN +h*(f_n.get(n));
			
			f_n.add(dy);
			
			
			double actual = Math.exp(x0+n*h);
			
			double absError = (actual -(f_n.get(n)) );
			double PercentError = 100.00*(absError/(Math.abs(actual)));

			
			
			String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
							+String.valueOf(fmt.format(f_n.get(n))), 
			
					String.valueOf(fmt.format(actual)),
					String.valueOf(fmt.format(absError)), 
					String.valueOf(fmt.format(PercentError))};
			
			System.out.println(Arrays.toString(data));
			
			
			
			
		}//ENDOF for loop	
		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
 		} //ENDOF EulersMETHOD()
	

	
	*/
	
	
	/*
	
public static void EulersMETHODno4 () {
		
		System.out.println(" step size = " +h);

		final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
		
		f_n.add(Y_o);
		
		
		String [] tableHeaders = { "N", "   Y(x) ", " ACTUAL" , " abs.ERROR", " % REL.ERROR" };
		System.out.println(Arrays.toString(tableHeaders));
		
		for (int n = 0; n<=(steps);n++) {
	
			double FN = f_n.get(n);	
			
			
			double dy = FN +h*(2*(x0+n*h)*FN);
			
			f_n.add(dy);
			
			
			double actual = Math.exp((x0+n*h)*(x0+n*h)-1);
			
			double absError = (actual -(f_n.get(n)) );
			double PercentError = 100.00*(absError/(Math.abs(actual)));

			
			
			String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
							+String.valueOf(fmt.format(f_n.get(n))), 
			
					String.valueOf(fmt.format(actual)),
					String.valueOf(fmt.format(absError)), 
					String.valueOf(fmt.format(PercentError))};
			
			System.out.println(Arrays.toString(data));
			
			
			
			
		}//ENDOF for loop	
		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
 		} //ENDOF EulersMETHOD()
	
	*/
	
	
	/*
	
public static void EulersMETHODno8 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
		
		
		double dy = FN +h*(       (x0+n*h)*FN +Math.sqrt(FN));
		
		f_n.add(dy);
		

		
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(f_n.get(n))) };
		
				
		
		System.out.println(Arrays.toString(data));
		
		
		
		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
	
	
	
	*/

/*

public static void EulersMETHODno9 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
		
		
		double dy = FN +h*(       (x0+n*h)*Math.pow(FN,2) - FN/(x0+n*h)   );
		
		f_n.add(dy);
		

		
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(f_n.get(n))) };
		
				
		
		System.out.println(Arrays.toString(data));
		
		
		
		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
	
	
*/

/*

	public static void RK4no11 () {
		
		System.out.println(" step size = " +h);

		final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
		
		f_n.add(Y_o);
		
		
		String [] tableHeaders = { "N", "   Y(x) " };
		System.out.println(Arrays.toString(tableHeaders));
		
		for (int n = 1; n<=(steps);n++) {

			double FN = f_n.get(n-1);	
			
			
			double k1 =  2*Math.cos(x0+n*h)*FN;
			double k2 =   2*Math.cos(x0+n*h+.5*h)*(FN+.5*h*k1);
			double k3 = 2*Math.cos(x0+n*h+.5*h)*(FN+.5*h*k2);
			double k4 =  2*Math.cos(x0+n*h+h)*(FN+h*k3);
			
			
			
			double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
			
			f_n.add(dy);
		
			String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
					
							+String.valueOf(fmt.format(dy)) };
	
			System.out.println(Arrays.toString(data));
			//System.out.println(k1 +"," + k2+""+k3+""+k4);

			
		}//ENDOF for loop	

		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
			} //ENDOF EulersMETHOD()
		
	*/
	
	
/*

public static void EulerNo11 () {
		
		System.out.println(" step size = " +h2);

		final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
		
		f_n2.add(Y_o2);
		
		
		String [] tableHeaders = { "N", "   Y(x) " };
		System.out.println(Arrays.toString(tableHeaders));
		
		for (int n = 1; n<=(steps2);n++) {

			double FNa = f_n2.get(n-1);	
			
			
			
			double dy2 = FNa +h2*(2*  (Math.cos(x02+n*h2))  *FNa);
			
			f_n2.add(dy2);

			String [] data2 = {"N ="+n, "y("+fmt.format((x02+n*h2))+")="
					
							+String.valueOf(fmt.format(f_n2.get(n))) };

			System.out.println(Arrays.toString(data2));

		}//ENDOF for loop		
		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
			} //ENDOF EulersMETHOD()
		
*/

	/*
	 * 
public static void RK4no12 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 1; n<=(steps);n++) {

		double FN = f_n.get(n-1);	
		
		
		double k1 =  FN*(10-2*FN);
		double k2 =   (FN+.5*h*k1)*(10-2*(FN+.5*h*k1));
		double k3 = (FN+.5*h*k2)*(10-2*(FN+.5*h*k2));
		double k4 =  (FN+h*k3)*(10-2*(FN+h*k3));
		
		
		
		double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
		
		f_n.add(dy);
	
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(dy)) };

		System.out.println(Arrays.toString(data));
		//System.out.println(k1 +"," + k2+""+k3+""+k4);

		
	}//ENDOF for loop	

	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
	
*/


/*
public static void EulerNo12 () {
	
	System.out.println(" step size = " +h2);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n2.add(Y_o2);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 1; n<=(steps2);n++) {

		double FNa = f_n2.get(n-1);	
		
		
		
		double dy2 = FNa +h2*( FNa*(10-2F*FNa));
		
		f_n2.add(dy2);

		String [] data2 = {"N ="+n, "y("+fmt.format((x02+n*h2))+")="
				
						+String.valueOf(fmt.format(f_n2.get(n))) };

		System.out.println(Arrays.toString(data2));

	}//ENDOF for loop		
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
*/	


/*


public static void ImprovedEulersMETHODno1 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
	
		double dy = FN +h*(  2*(x0+n*h)  -  3*(FN) + 1       );
		double ddy = FN +h*(  (2*(x0+n*h)  -  3*(FN) + 1)   +    (2*(x0+(n+1)*h)  -  3*(dy) + 1)     )*0.5;
		
		f_n.add(ddy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(FN)) };
		
				
		
		System.out.println(Arrays.toString(data));

	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF ImprovedEulersMETHODno1 ()
*/

/*
public static void ImprovedEulersMETHODno3 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
	
		double dy = FN +h*( ( 1+ Math.pow(FN, 2))      );
		double ddy = FN +h*(  ( 1+ Math.pow(FN, 2))   +    ( 1+ Math.pow(dy, 2))      )*0.5;
		
		f_n.add(ddy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(FN)) }; // ddy gets added to arraylist then becomes FN on next cycle
		
				
		
		System.out.println(Arrays.toString(data));

	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF ImprovedEulersMETHODno3 ()
*/

/*

public static void ImprovedEulersMETHODno4 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
	
		double dy = FN +h*( ( Math.pow((x0+n*h), 2)   +   Math.pow((FN), 2) )  );
		double ddy = FN +h*(  ( Math.pow((x0+n*h), 2)   +   Math.pow((FN), 2) )   + ( Math.pow((x0+(n+1)*h), 2)   +   Math.pow((dy), 2) )  )*0.5;
		
		f_n.add(ddy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(FN)) }; // ddy gets added to arraylist then becomes FN on next cycle
		
				
		
		System.out.println(Arrays.toString(data));

	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF ImprovedEulersMETHODno3 ()

//TAKE NOT THAT IN THE DDY SCRIPT THERE IS, (x0+(n+1)*h)

*/
/*
public static void ImprovedEulersMETHODno10 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
	
		double dy = FN +h*( FN -  Math.pow(FN, 2) );
		double ddy = FN +h*(  (FN -Math.pow(FN, 2)) + (dy -Math.pow(dy, 2))    )*0.5;
		
		f_n.add(ddy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(FN)) }; // ddy gets added to arraylist then becomes FN on next cycle
		
				
		
		System.out.println(Arrays.toString(data));

	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF ImprovedEulersMETHODno3 ()

//TAKE NOT THAT IN THE DDY SCRIPT THERE IS, (x0+(n+1)*h)

*/

/*
public static void ImprovedEulersMETHODno11 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.#####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) ", " ACTUAL" , " abs.ERROR", " % REL.ERROR" };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		
		
		
		double FN = f_n.get(n);	
		
		
		
		double dy = FN +h*( Math.pow((x0+n*h)+FN-1, 2) );
		double ddy = FN +h*(  Math.pow((x0+n*h)+FN-1, 2) + Math.pow((x0+(n+1)*h)+dy-1, 2)    )*0.5;
		
		f_n.add(ddy);
		
		
		double actual = Math.tan(  (x0+n*h)+Math.PI*(0.25)  )    + 1 - (x0+n*h);
		
		double absError = (actual -(f_n.get(n)) );
		double PercentError = 100.00*(absError/(Math.abs(actual)));

		
		
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(f_n.get(n))), 
		
				String.valueOf(fmt.format(actual)),
				String.valueOf(fmt.format(absError)), 
				String.valueOf(fmt.format(PercentError))};
		
		System.out.println(Arrays.toString(data));
		
		
		
		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()

*/

/*	
	
	static ArrayList<Double> EU = new ArrayList<Double>();
	
	public static void ImprovedEulersVsEULERno12 () {
		
		System.out.println(" step size = " +h);

		final DecimalFormat fmt = new DecimalFormat("0.#####");///Formats decimals for results of calc
		
		f_n.add(Y_o);
		
		
		String [] tableHeaders = { "N", "   ImprovedEULER ", " EULERS" , " Difference", " % REL.Difference" };
		System.out.println(Arrays.toString(tableHeaders));
		
		
		EU.add(Y_o); // for euler method list
		for (int n = 0; n<=(steps)+1;n++) {

			
		
			double eeu = EU.get(n);
			
			double EuM = eeu +h*(    Math.pow(  (x0+(n)*h) ,2)+   Math.pow(eeu, 3)       );
			
			EU.add(EuM); // for EU method list, becomes eeu on next loop cycle
			
			
			
			double FN = f_n.get(n);	
			double dy = FN +h*(    Math.pow(  (x0+(n)*h) ,2)+   Math.pow(FN, 3)       );
			double ddy = FN +h*(   Math.pow(x0+(n)*h,2)+Math.pow(FN, 3)  +     Math.pow(x0+(n+1)*h,2)+Math.pow(EuM, 3)    )*0.5;
			
			f_n.add(ddy);//ddy becomes FN on next loop cycle FOR IMPROVED METHOD LIST
			
			
		
			
			double absError = (FN -(eeu) );
			double PercentError = 100.00*(absError/(Math.abs(FN)));

			
			
			String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
							+String.valueOf(fmt.format(FN)), 
			
					String.valueOf(fmt.format(eeu)),
					String.valueOf(fmt.format(absError)), 
					String.valueOf(fmt.format(PercentError))};
			
			System.out.println(Arrays.toString(data));
			
			
			
			
		}//ENDOF for loop	
		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +(steps+1));
			} //ENDOF EulersMETHOD()

*/

/*	
public static void ImprovedEulersVsEULERno12a () {
		
		System.out.println(" EULERS METHOD step size = " +h2);

		final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
		
		f_n2.add(Y_o2);
		
		
		String [] tableHeaders = { "N", "   Y(x) " };
		System.out.println(Arrays.toString(tableHeaders));
		
		for (int n = 0; n<=(steps2)+1;n++) {

			double FNa = f_n2.get(n);	
			
			
			
			double dy2 = FNa +h2*( Math.pow(  (x0+(n)*h) ,2)+   Math.pow(FNa, 3));
			
			f_n2.add(dy2);

			String [] data2 = {"N ="+n, "y("+fmt.format((x02+n*h2))+")="
					
							+String.valueOf(fmt.format(f_n2.get(n))) };

			System.out.println(Arrays.toString(data2));

		}//ENDOF for loop		
		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +(steps+1));
			} //ENDOF EulersMETHOD()
	
	*/

	
	
	/*
	
	
	public static void RK4_9_2__no1_comparedTo9_1_No11() {
		
		System.out.println(" step size = " +h);

		final DecimalFormat fmt = new DecimalFormat("0.#####");///Formats decimals for results of calc
		
		f_n.add(Y_o);
		
		
		String [] tableHeaders = { "N", "   Y(x) ", " ACTUAL" , " abs.ERROR", " % REL.ERROR" };
		System.out.println(Arrays.toString(tableHeaders));
		
		for (int n = 0; n<=(steps);n++) {

			
			
			
double FN = f_n.get(n);	
			
			
			double k1 =  Math.pow((x0+n*h)+FN-1, 2) ;
			double k2 =   Math.pow((x0+n*h+.5*h)+(FN+.5*h*k1)-1, 2) ;
			double k3 =  Math.pow((x0+n*h+.5*h)+(FN+.5*h*k2)-1, 2) ;
			double k4 =  Math.pow((x0+n*h+h)+(FN+h*k3)-1, 2) ;
			
			
			
			double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
			
			f_n.add(dy);
			
			
			double actual = Math.tan(  (x0+n*h)+Math.PI*(0.25)  )    + 1 - (x0+n*h);
			
			double absError = (actual -(FN) );
			double PercentError = 100.00*(absError/(Math.abs(actual)));

			
			
			String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
							+String.valueOf(fmt.format(FN)), 
			
					String.valueOf(fmt.format(actual)),
					String.valueOf(fmt.format(absError)), 
					String.valueOf(fmt.format(PercentError))};
			
			System.out.println(Arrays.toString(data));
			
			
			
			
		}//ENDOF for loop	
		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
			} //ENDOF EulersMETHOD()
			
			*/
			

/*	
public static void RK4_9_2_No3() {
	
	
	
		
		System.out.println(" step size = " +h);

		final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
		
		f_n.add(Y_o);
		
		
		String [] tableHeaders = { "N", "   Y(x) " };
		System.out.println(Arrays.toString(tableHeaders));
		
		for (int n = 0; n<=(steps);n++) {

			
			
			
double FN = f_n.get(n);	
			
			
			double k1 =  2*(x0+n*h) - 3*(FN) +1;
			double k2 =   2*(x0+n*h+.5*h) - 3*(FN+.5*h*k1) +1;
			double k3 =  2*(x0+n*h+.5*h) - 3*(FN+.5*h*k2) +1;
			double k4 =  2*(x0+n*h+h) - 3*(FN+h*k3) +1;
			
			
			
			double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
			
			f_n.add(dy);
	
			String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
							+String.valueOf(fmt.format(FN))  };
	
			System.out.println(Arrays.toString(data));

			
		}//ENDOF for loop	
		System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
			} //ENDOF EulersMETHOD()
	*/



/*
	
public static void RK4_9_2_No7() {
	
	
	 
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		
		
		
double FN = f_n.get(n);	
		
		
		double k1 =  Math.exp(0-FN);
		double k2 =   Math.exp(0-(FN+0.5*h*k1));
		double k3 =  Math.exp(0-(FN+0.5*h*k2));
		double k4 =  Math.exp(0-(FN+h*k3));
		
		
		
		double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
		
		f_n.add(dy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(FN))  };

		System.out.println(Arrays.toString(data));

		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()

*/


/*


public static void RK4_9_2_No10() {
	
	
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		
		
		
double FN = f_n.get(n);	
		
		
		double k1 =  (x0+n*h)*(FN)+Math.sqrt(FN);
		double k2 =  (x0+n*h+.5*h)*(FN+.5*h*k1)+Math.sqrt(FN+.5*h*k1);
		double k3 =  (x0+n*h+.5*h)*(FN+.5*h*k2)+Math.sqrt(FN+.5*h*k2);
		double k4 =  (x0+n*h+h)*(FN+h*k3)+Math.sqrt(FN+h*k3);
		
		
		
		double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
		
		f_n.add(dy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(FN))  };

		System.out.println(Arrays.toString(data));

		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()

*/

/*



public static void RK4_9_2_No11() {
	
	
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.###########");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		
		
		
double FN = f_n.get(n);	
		
		
		double k1 =  (x0+n*h)*(Math.pow(FN, 2))   -  (x0+n*h)*Math.pow(FN,-1)       ;
		double k2 =  (x0+n*h+.5*h)*(Math.pow((FN+.5*h*k1), 2))   -  (x0+n*h+.5*h)*Math.pow((FN+.5*h*k1),-1)       ;
		double k3 =  (x0+n*h+.5*h)*(Math.pow((FN+.5*h*k2), 2))   -  (x0+n*h+.5*h)*Math.pow((FN+.5*h*k2),-1)       ;
		double k4 =  (x0+n*h+h)*(Math.pow((FN+h*k3), 2))   -  (x0+n*h+h)*Math.pow((FN+h*k3),-1)             ;
		
		
		
		double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
		
		f_n.add(dy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(FN))  };

		System.out.println(Arrays.toString(data));

		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()

	
	
	*/
	
/*


public static void ImprovedEulersMETHOD_9_4no3 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.####");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
	
		double dy = FN +h*( ( 1+ Math.pow(FN, 2))      );
		double ddy = FN +h*(  ( 1+ Math.pow(FN, 2))   +    ( 1+ Math.pow(dy, 2))      )*0.5;
		
		f_n.add(ddy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(FN)) }; // ddy gets added to arraylist then becomes FN on next cycle
		
				
		
		System.out.println(Arrays.toString(data));

	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF ImprovedEulersMETHODno3 ()

	*/
	
	
	

		
	
	




public static void project1 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.#########");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	f_n2.add(Y_o);
	
	String [] tableHeaders = { "N", "   Y(x) ", " ACTUAL" , " abs.ERROR", " % REL.ERROR" };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		
		
		
		double FN = f_n.get(n);	
		
		
		
		double dy = FN +h*( Math.sin(x0+n*h)*(1-FN) );
		double ddy = FN +h*(  Math.sin(x0+n*h)*(1-FN) + Math.sin(x0+(n+1)*h)*(1-dy)    )*0.5;
		
		f_n.add(ddy);
		
		
		double actual = 1  + (Y_o-1)*Math.exp(Math.cos(x0+n*h)-1);
		f_n2.add(actual);
		double absError = (actual -(f_n.get(n)) );
		double PercentError = 100.00*(absError/(Math.abs(actual)));
		
		
		
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(f_n.get(n))), 
		
				String.valueOf(fmt.format(actual)),
				String.valueOf(fmt.format(absError)), 
				String.valueOf(fmt.format(PercentError))};
		
		System.out.println(Arrays.toString(data));
		
		
		
		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
	
	
/*	
	
public static void EUproject1 () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.########");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) ", " ACTUAL" , " abs.ERROR", " % REL.ERROR" };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
		
		
		double dy = FN +h*( Math.sin(x0+n*h)*(1-FN) );
		
		f_n.add(dy);
		
		
		double actual = 1  + (Y_o-1)*Math.exp(Math.cos(x0+n*h)-1);
		
		double absError = (actual -(f_n.get(n)) );
		double PercentError = 100.00*(absError/(Math.abs(actual)));

		
		
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(f_n.get(n))), 
		
				String.valueOf(fmt.format(actual)),
				String.valueOf(fmt.format(absError)), 
				String.valueOf(fmt.format(PercentError))};
		
		System.out.println(Arrays.toString(data));
		
		
		
		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
	
	*/
	
public static void RK4_Project1() {
	
	
	
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.#######");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	f_n2.add(Y_o);
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double actual = 1  + (Y_o-1)*Math.exp(Math.cos(x0+n*h)-1);
		f_n2.add(actual);
		
		
double FN = f_n.get(n);	
		
		
		double k1 =  ( Math.sin(x0+n*h)*(1-FN) );
		double k2 =  ( Math.sin(x0+n*h+.5*h)  *  (1-(FN+.5*h*k1) )   );
		double k3 =  ( Math.sin(x0+n*h+.5*h)*(1-(FN+.5*h*k2)) );
		double k4 =  ( Math.sin(x0+n*h+h)*(1-(FN+h*k3)) );
		
		
		
		double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
		
		f_n.add(dy);

		double absError = (actual -(f_n.get(n)) );
		double PercentError = 100.00*(absError/(Math.abs(actual)));

		
		
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(f_n.get(n))), 
		
				String.valueOf(fmt.format(actual)),
				String.valueOf(fmt.format(absError)), 
				String.valueOf(fmt.format(PercentError))};
		
		System.out.println(Arrays.toString(data));

		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
	


public static void RK4_Project1_partII() {
	
	
	
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.##########");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	f_n2.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   RK4 ", " ImprovedEU" , " abs.ERROR", " % REL.ERROR" };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {
		
		
		
		double fNA = f_n.get(n);

		double f  = fNA +h*(fNA -fNA*fNA + 1.14*Math.cos(Math.exp(0.5*(x0+n*h))))   ;
		double ddy = fNA +h*(  fNA -fNA*fNA + 1.14*Math.cos(Math.exp(0.5*(x0+(n)*h))) +    (f -f*f + 1.14*Math.cos(Math.exp(0.5*(x0+(n+1)*h))))    )*0.5;
	
		f_n2.add(ddy);
		
		
double FN = f_n.get(n);	
		
		
		double k1 =  FN -FN*FN + 1.14*Math.cos(Math.exp(0.5*(x0+n*h)));
		double k2 =  (FN+0.5*h*k1) -(FN+0.5*h*k1)*(FN+0.5*h*k1) + 1.14*Math.cos(Math.exp(0.5*(x0+n*h+.5*h)));
		double k3 =  (FN+0.5*h*k2) -(FN+0.5*h*k2)*(FN+0.5*h*k2) + 1.14*Math.cos(Math.exp(0.5*(x0+n*h+.5*h)));
		double k4 =  (FN+h*k3) -(FN+h*k1)*(FN+h*k1) + 1.14*Math.cos(Math.exp(0.5*(x0+n*h+h)));
		
		
		
		double dy = (FN +(h/6)*( k1+2*k2+2*k3+k4   ));
		
		f_n.add(dy);
		
		
		

		double absError = (fNA -FN) ;
		double PercentError = 100.00*(absError/(Math.abs(f)));

		
		
		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
						+String.valueOf(fmt.format(f_n.get(n))), 
		
				String.valueOf(fmt.format(fNA)),
				String.valueOf(fmt.format(absError)), 
				String.valueOf(fmt.format(PercentError))};
		
		System.out.println(Arrays.toString(data));

		
	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF EulersMETHOD()
	









public static void MIdTerm () {
	
	System.out.println(" step size = " +h);

	final DecimalFormat fmt = new DecimalFormat("0.#######");///Formats decimals for results of calc
	
	f_n.add(Y_o);
	
	
	String [] tableHeaders = { "N", "   Y(x) " };
	System.out.println(Arrays.toString(tableHeaders));
	
	for (int n = 0; n<=(steps);n++) {

		double FN = f_n.get(n);	
	
		double dy = FN +h*(Math.pow(x0+n*h , 0.5) +(x0+n*h)*Math.sin(5*FN));
		double ddy = FN +h*(  Math.pow(x0+n*h , 0.5) +(x0+n*h)*Math.sin(5*FN)   +    Math.pow(x0+(n+1)*h , 0.5) +(x0+(n+1)*h)*Math.sin(5*dy)      )*0.5;
		
		f_n.add(ddy);

		String [] data = {"N ="+n, "y("+fmt.format((x0+n*h))+")="
				
						+String.valueOf(fmt.format(FN)) }; // ddy gets added to arraylist then becomes FN on next cycle
		
				
		
		System.out.println(Arrays.toString(data));

	}//ENDOF for loop	
	System.out.println("ArrayList Size = " +f_n.size() +" , Euler Steps = " +steps);
		} //ENDOF ImprovedEulersMETHODno3 ()





















//////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////
//GRAPHICS	
//////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////



	 public static void EULER(Graphics g) {
		 //RK4no11();
		//RK4no12();
		 //ImprovedEulersMETHODno1 ();
		 //ImprovedEulersMETHODno11 ();
		// ImprovedEulersVsEULERno12 ();
		 
		 project1();
		 //EUproject1 ();
		 //RK4_Project1();
		 //RK4_Project1_partII();
		     
		  Graphics2D g3 = (Graphics2D) g;
		     GeneralPath path = new GeneralPath(GeneralPath.WIND_EVEN_ODD, f_n.size());
		     
		     g3.setStroke(new BasicStroke(0.003f));
		     g3.setPaint(Color.BLACK);
		     path = new GeneralPath(GeneralPath.WIND_EVEN_ODD, f_n.size());
		         
		         path.moveTo(0, 0);
				
		         for (int i = 0; i < f_n.size()-1; i++) {
			            
			            path.lineTo(   i*h  ,   f_n.get(i) );
			        }//ENDOF for loop
		         g3.draw(path);
		       
	        }//ENDOF paintEULER
	
	
	 public static void EULER22(Graphics g) {
		
		 //EulerNo11();
			//EulerNo12();
		// ImprovedEulersVsEULERno12a ();
		 
		 
		 project1();
		 //RK4_Project1();
		 //RK4_Project1_partII();
		     
		  Graphics2D g3 = (Graphics2D) g;
		     
		       
		       GeneralPath path2 = new GeneralPath(GeneralPath.WIND_EVEN_ODD, f_n2.size());
		       g3.setStroke(new BasicStroke(0.003f));
		       g3.setPaint(Color.RED);
			     path2 = new GeneralPath(GeneralPath.WIND_EVEN_ODD, f_n2.size());
			     path2.moveTo(0, 0);
			     
			     
		       
		         for (int i = 0; i < f_n2.size(); i++) {
			            
			            path2.lineTo(   i*h2  ,   f_n2.get(i) );
			        }//ENDOF for loop
			       
			        ;
			        g3.draw(path2);
			        //path2.closePath();
		     
	        }//ENDOF paintEULER22
	
	
	
	 
		
	 
	 
	 
	 
	 
	
}//ENDOF class

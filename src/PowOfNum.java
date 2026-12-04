
import java.lang.Math;

public class PowOfNum {
	    static double Pow(double x,double n) {
		if(n==0) 
		return 0;
		
		 double Power=Math.pow(x, n);
		 return Power;
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         double a=3;
         double b=4;
         //Pow(a,b);
         System.out.println(Pow(a,b));
	}

}

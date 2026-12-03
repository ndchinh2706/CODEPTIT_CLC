import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a){
		Scanner sc=new Scanner(System.in);
		double x=sc.nextDouble(),y=sc.nextDouble();
		if(x==0)
			System.out.println(y==0?"VSN":"VN");
		else{
			double r=-y/x;
			if(r==0)
				r=0;
			System.out.println(String.format(Locale.US,"%.2f",r));
		}
	}
}

import java.util.*;
import java.math.BigInteger;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			BigInteger a=new BigInteger(sc.next()),b=new BigInteger(sc.next());
			o.append(a.divide(a.gcd(b)).multiply(b)).append("\n");
		}
		System.out.print(o);
	}
}

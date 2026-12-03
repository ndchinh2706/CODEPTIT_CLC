import java.util.*;
import java.math.BigInteger;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String x=sc.next(),y=sc.next();
			String r=new BigInteger(x).subtract(new BigInteger(y)).abs().toString();
			int n=Math.max(x.length(),y.length());
			for(int i=r.length();i<n;i++)
				o.append('0');
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

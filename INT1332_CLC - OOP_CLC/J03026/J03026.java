import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String x=sc.next(),y=sc.next();
			o.append(x.equals(y)?-1:Math.max(x.length(),y.length())).append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next();
			int n=s.length(),d=0;
			boolean f=new StringBuilder(s).reverse().toString().equals(s)&&s.charAt(0)=='8'&&s.charAt(n-1)=='8';
			for(int i=0;i<n;i++)
				d+=s.charAt(i)-'0';
			o.append(f&&d%10==0?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

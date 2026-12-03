import java.util.*;
public class Main{
	static int[] r(String s){
		int n=s.length(),d=0;
		for(int i=0;i<n;i++)
			d+=s.charAt(i)-'A';
		int[] x=new int[n];
		for(int i=0;i<n;i++)
			x[i]=(s.charAt(i)-'A'+d)%26;
		return x;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next();
			int h=s.length()/2;
			int[] a=r(s.substring(0,h)),b=r(s.substring(h));
			for(int i=0;i<h;i++)
				o.append((char)('A'+(a[i]+b[i])%26));
			o.append("\n");
		}
		System.out.print(o);
	}
}

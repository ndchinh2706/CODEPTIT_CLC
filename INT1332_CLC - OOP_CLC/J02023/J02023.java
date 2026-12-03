import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt(),s=sc.nextInt();
		if(s==0||s>9*n){
			System.out.println("-1 -1");
			return;
		}
		StringBuilder b=new StringBuilder();
		int r=s;
		for(int i=0;i<n;i++){
			int d=Math.min(9,r);
			b.append(d);
			r-=d;
		}
		char[] c=new char[n];
		r=s-1;
		for(int i=n-1;i>=0;i--){
			int d=Math.min(9,r);
			c[i]=(char)('0'+d);
			r-=d;
		}
		c[0]+=1;
		System.out.println(new String(c)+" "+b);
	}
}

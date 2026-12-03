import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String a=sc.next(),b=sc.next();
			int n=a.length();
			int[] q=new int[n+1];
			for(int i=n-1;i>=0;i--)
				q[i]=q[i+1]+(a.charAt(i)=='?'?1:0);
			long r=0;
			for(int i=0;i<n;i++){
				char x=a.charAt(i),y=b.charAt(i);
				long p=(long)Math.pow(10,q[i+1]);
				if(x=='?')
					r+=(9-(y-'0'))*p;
				else{
					if(x>y)
						r+=p;
					if(x!=y)
						break;
				}
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

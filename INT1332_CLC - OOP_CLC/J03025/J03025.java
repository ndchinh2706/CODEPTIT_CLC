import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next();
			int n=s.length(),d=0;
			for(int i=0;i<n/2;i++)
				if(s.charAt(i)!=s.charAt(n-1-i))
					d++;
			o.append(d==1||(d==0&&n%2==1)?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

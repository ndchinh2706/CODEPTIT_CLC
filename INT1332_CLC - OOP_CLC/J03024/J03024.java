import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next();
			if(!s.matches("[1-9][0-9]*")){
				o.append("INVALID\n");
				continue;
			}
			int c=0,l=0;
			for(int i=0;i<s.length();i++)
				if((s.charAt(i)-'0')%2==0)
					c++;
				else
					l++;
			boolean f=s.length()%2==0?c>l:l>c;
			o.append(f?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

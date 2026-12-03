import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next();
			boolean f=new StringBuilder(s).reverse().toString().equals(s);
			for(int i=0;i<s.length();i++)
				if("2357".indexOf(s.charAt(i))<0)
					f=false;
			o.append(f?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

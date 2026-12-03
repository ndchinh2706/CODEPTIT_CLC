import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next();
			int r=0;
			for(int i=0;i<s.length();i++)
				r=(r*10+s.charAt(i)-'0')%11;
			o.append(r==0?1:0).append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
public class Main{
	static int v(char c){
		return "IVXLCDM".indexOf(c)<0?0:new int[]{1,5,10,50,100,500,1000}["IVXLCDM".indexOf(c)];
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next();
			int r=0,n=s.length();
			for(int i=0;i<n;i++){
				int x=v(s.charAt(i));
				if(i+1<n&&x<v(s.charAt(i+1)))
					r-=x;
				else
					r+=x;
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

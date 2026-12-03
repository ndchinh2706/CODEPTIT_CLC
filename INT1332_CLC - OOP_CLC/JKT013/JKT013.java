import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			int n=sc.nextInt(),c=0;
			StringBuilder r=new StringBuilder();
			for(int l=n;l>=1;l--)
				for(int m=(1<<l)-1;m>=0;m--){
					for(int i=l-1;i>=0;i--)
						r.append((m>>i&1)==1?'8':'6');
					r.append(' ');
					c++;
				}
			o.append(c).append("\n").append(r.toString().trim()).append("\n");
		}
		System.out.print(o);
	}
}

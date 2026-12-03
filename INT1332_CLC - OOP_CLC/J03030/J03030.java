import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String s=br.readLine().trim();
		int a=0,b=0;
		for(int i=0;i<s.length();i++){
			int x,y;
			if(s.charAt(i)=='A'){
				x=Math.min(a,b+1);
				y=Math.min(b+1,a+1);
			}
			else{
				x=Math.min(a+1,b+1);
				y=Math.min(b,a+1);
			}
			a=x;
			b=y;
		}
		System.out.println(a);
	}
}

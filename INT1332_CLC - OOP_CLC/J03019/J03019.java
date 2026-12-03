import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String s=br.readLine().trim();
		StringBuilder o=new StringBuilder();
		char m=0;
		for(int i=s.length()-1;i>=0;i--)
			if(s.charAt(i)>=m){
				m=s.charAt(i);
				o.append(m);
			}
		System.out.println(o.reverse());
	}
}

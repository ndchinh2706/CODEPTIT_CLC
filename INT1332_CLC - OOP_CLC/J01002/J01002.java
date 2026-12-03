import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			long n=Long.parseLong(br.readLine().trim());
			o.append(n*(n+1)/2).append("\n");
		}
		System.out.print(o);
	}
}

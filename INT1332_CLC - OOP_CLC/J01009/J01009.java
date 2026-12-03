import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		long s=0,p=1;
		for(int i=1;i<=n;i++){
			p*=i;
			s+=p;
		}
		System.out.println(s);
	}
}

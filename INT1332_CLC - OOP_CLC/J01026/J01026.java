import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			in.nextToken();
			long n=(long)in.nval;
			long r=(long)Math.sqrt((double)n);
			while(r*r>n)
				r--;
			while((r+1)*(r+1)<=n)
				r++;
			o.append(r*r==n?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	static long g(long a,long b){
		return b==0?a:g(b,a%b);
	}
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			in.nextToken();
			int n=(int)in.nval;
			long[] v=new long[n];
			for(int i=0;i<n;i++){
				in.nextToken();
				v[i]=(long)in.nval;
			}
			o.append(v[0]);
			for(int i=1;i<n;i++)
				o.append(" ").append(v[i-1]/g(v[i-1],v[i])*v[i]);
			o.append(" ").append(v[n-1]).append("\n");
		}
		System.out.print(o);
	}
}

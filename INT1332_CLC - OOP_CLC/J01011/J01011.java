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
			long x=(long)in.nval;
			in.nextToken();
			long y=(long)in.nval;
			long g=g(x,y);
			o.append(x/g*y).append(" ").append(g).append("\n");
		}
		System.out.print(o);
	}
	static long g(long x,long y){
		return y==0?x:g(y,x%y);
	}
}

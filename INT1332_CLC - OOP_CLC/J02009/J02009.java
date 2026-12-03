import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval;
		long[][] v=new long[n][2];
		for(int i=0;i<n;i++){
			in.nextToken();
			v[i][0]=(long)in.nval;
			in.nextToken();
			v[i][1]=(long)in.nval;
		}
		Arrays.sort(v,new Comparator<long[]>(){
			public int compare(long[] x,long[] y){
				return Long.compare(x[0],y[0]);
			}
		});
		long c=0;
		for(int i=0;i<n;i++)
			c=Math.max(c,v[i][0])+v[i][1];
		System.out.println(c);
	}
}

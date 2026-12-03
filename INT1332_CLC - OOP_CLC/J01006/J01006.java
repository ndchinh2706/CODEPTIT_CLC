import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		long[] f=new long[93];
		f[1]=1;
		f[2]=1;
		for(int i=3;i<93;i++)
			f[i]=f[i-1]+f[i-2];
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			in.nextToken();
			o.append(f[(int)in.nval]).append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		int[] v=new int[8];
		for(int i=0;i<8;i++){
			in.nextToken();
			v[i]=(int)in.nval;
		}
		int x1=Math.min(v[0],v[4]),y1=Math.min(v[1],v[5]),x2=Math.max(v[2],v[6]),y2=Math.max(v[3],v[7]);
		long s=Math.max(x2-x1,y2-y1);
		System.out.println(s*s);
	}
}

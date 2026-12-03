import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval;
		in.nextToken();
		int m=(int)in.nval;
		boolean[] x=new boolean[1001];
		for(int i=0;i<n+m;i++){
			in.nextToken();
			x[(int)in.nval]=true;
		}
		StringBuilder o=new StringBuilder();
		for(int i=0;i<1001;i++)
			if(x[i])
				o.append(i).append(" ");
		System.out.println(o.toString().trim());
	}
}

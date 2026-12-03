import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval,m=0;
		boolean[] c=new boolean[201];
		for(int i=0;i<n;i++){
			in.nextToken();
			int x=(int)in.nval;
			c[x]=true;
			m=Math.max(m,x);
		}
		StringBuilder o=new StringBuilder();
		for(int i=1;i<=m;i++)
			if(!c[i])
				o.append(i).append("\n");
		System.out.print(o.length()==0?"Excellent!\n":o);
	}
}

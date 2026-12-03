import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval;
		int[] v=new int[n];
		for(int i=0;i<n;i++){
			in.nextToken();
			v[i]=(int)in.nval;
		}
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n-1;i++){
			int k=i;
			for(int j=i+1;j<n;j++)
				if(v[j]<v[k])
					k=j;
			int x=v[i];
			v[i]=v[k];
			v[k]=x;
			o.append("Buoc ").append(i+1).append(":");
			for(int j=0;j<n;j++)
				o.append(" ").append(v[j]);
			o.append("\n");
		}
		System.out.print(o);
	}
}

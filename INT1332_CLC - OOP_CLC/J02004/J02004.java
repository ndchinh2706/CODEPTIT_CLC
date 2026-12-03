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
			int n=(int)in.nval;
			int[] v=new int[n];
			for(int i=0;i<n;i++){
				in.nextToken();
				v[i]=(int)in.nval;
			}
			boolean k=true;
			for(int i=0;i<n/2;i++)
				if(v[i]!=v[n-1-i])
					k=false;
			o.append(k?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

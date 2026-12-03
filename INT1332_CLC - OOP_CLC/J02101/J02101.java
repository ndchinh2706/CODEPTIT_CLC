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
			int[][] v=new int[n][n];
			for(int i=0;i<n;i++)
				for(int j=0;j<n;j++){
					in.nextToken();
					v[i][j]=(int)in.nval;
				}
			for(int i=0;i<n;i++)
				for(int j=0;j<n;j++)
					o.append(v[i][i%2==0?j:n-1-j]).append(" ");
			o.append("\n");
		}
		System.out.print(o);
	}
}

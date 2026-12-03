import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		for(int c=1;c<=t;c++){
			in.nextToken();
			int n=(int)in.nval;
			in.nextToken();
			int m=(int)in.nval;
			long[][] v=new long[n][m];
			for(int i=0;i<n;i++)
				for(int j=0;j<m;j++){
					in.nextToken();
					v[i][j]=(long)in.nval;
				}
			o.append("Test ").append(c).append(":\n");
			for(int i=0;i<n;i++){
				for(int j=0;j<n;j++){
					long s=0;
					for(int k=0;k<m;k++)
						s+=v[i][k]*v[j][k];
					o.append(s).append(j<n-1?" ":"\n");
				}
			}
		}
		System.out.print(o);
	}
}

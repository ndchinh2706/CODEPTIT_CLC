import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval;
		int[] v=new int[n*n];
		for(int i=0;i<n*n;i++){
			in.nextToken();
			v[i]=(int)in.nval;
		}
		Arrays.sort(v);
		int[][] m=new int[n][n];
		int u=0,d=n-1,l=0,r=n-1,k=0;
		while(k<n*n){
			for(int j=l;j<=r;j++)
				m[u][j]=v[k++];
			u++;
			for(int i=u;i<=d;i++)
				m[i][r]=v[k++];
			r--;
			for(int j=r;j>=l&&u<=d;j--)
				m[d][j]=v[k++];
			d--;
			for(int i=d;i>=u&&l<=r;i--)
				m[i][l]=v[k++];
			l++;
		}
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++){
			for(int j=0;j<n;j++)
				o.append(m[i][j]).append(" ");
			o.append("\n");
		}
		System.out.print(o);
	}
}

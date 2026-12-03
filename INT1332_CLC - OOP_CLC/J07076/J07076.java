import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		StreamTokenizer st=new StreamTokenizer(new BufferedReader(new FileReader("MATRIX.in")));
		st.nextToken();
		int t=(int)st.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			st.nextToken();
			int n=(int)st.nval;
			st.nextToken();
			int m=(int)st.nval;
			st.nextToken();
			int c=(int)st.nval-1;
			int[][] a=new int[n][m];
			for(int i=0;i<n;i++)
				for(int j=0;j<m;j++){
					st.nextToken();
					a[i][j]=(int)st.nval;
				}
			int[] b=new int[n];
			for(int i=0;i<n;i++)
				b[i]=a[i][c];
			Arrays.sort(b);
			for(int i=0;i<n;i++)
				a[i][c]=b[i];
			for(int i=0;i<n;i++){
				for(int j=0;j<m;j++)
					o.append(j>0?" ":"").append(a[i][j]);
				o.append("\n");
			}
		}
		System.out.print(o);
	}
}

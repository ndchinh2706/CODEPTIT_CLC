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
			in.nextToken();
			int k=(int)in.nval;
			int[] v=new int[n];
			for(int i=0;i<n;i++){
				in.nextToken();
				v[i]=(int)in.nval;
			}
			Arrays.sort(v);
			long c=0;
			int l=0;
			for(int j=0;j<n;j++){
				while(v[j]-v[l]>=k)
					l++;
				c+=j-l;
			}
			o.append(c).append("\n");
		}
		System.out.print(o);
	}
}

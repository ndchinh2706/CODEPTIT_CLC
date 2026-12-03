import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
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
		for(int i=0;i<n&&k>0&&v[i]<0;i++){
			v[i]=-v[i];
			k--;
		}
		long s=0;
		int m=Integer.MAX_VALUE;
		for(int i=0;i<n;i++){
			s+=v[i];
			m=Math.min(m,v[i]);
		}
		if(k%2==1)
			s-=2*m;
		System.out.println(s);
	}
}

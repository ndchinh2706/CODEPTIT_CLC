import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval;
		int[] s=new int[n];
		int k=0;
		for(int i=0;i<n;i++){
			in.nextToken();
			int x=(int)in.nval;
			if(k>0&&(s[k-1]+x)%2==0)
				k--;
			else
				s[k++]=x;
		}
		System.out.println(k);
	}
}

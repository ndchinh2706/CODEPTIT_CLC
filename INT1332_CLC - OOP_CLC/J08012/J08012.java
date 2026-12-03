import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		StreamTokenizer st=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		st.nextToken();
		int n=(int)st.nval;
		int[] d=new int[n+1];
		for(int i=0;i<n-1;i++){
			st.nextToken();
			d[(int)st.nval]++;
			st.nextToken();
			d[(int)st.nval]++;
		}
		boolean ok=false;
		for(int i=1;i<=n;i++)
			if(d[i]==n-1)
				ok=true;
		System.out.println(ok?"Yes":"No");
	}
}

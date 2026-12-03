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
			long n=(long)in.nval;
			long c=0;
			for(long i=1;i*i<=n;i++)
				if(n%i==0){
					if(i%2==0)
						c++;
					long j=n/i;
					if(j!=i&&j%2==0)
						c++;
				}
			o.append(c).append("\n");
		}
		System.out.print(o);
	}
}

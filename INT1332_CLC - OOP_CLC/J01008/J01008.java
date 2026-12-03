import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		for(int k=1;k<=t;k++){
			in.nextToken();
			long n=(long)in.nval;
			o.append("Test ").append(k).append(":");
			for(long i=2;i*i<=n;i++){
				int c=0;
				while(n%i==0){
					n/=i;
					c++;
				}
				if(c>0)
					o.append(" ").append(i).append("(").append(c).append(")");
			}
			if(n>1)
				o.append(" ").append(n).append("(1)");
			o.append("\n");
		}
		System.out.print(o);
	}
}

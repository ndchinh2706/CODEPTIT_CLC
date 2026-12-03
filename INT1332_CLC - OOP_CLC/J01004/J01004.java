import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer in=new StreamTokenizer(br);
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			in.nextToken();
			long n=(long)in.nval;
			o.append(p(n)?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
	static boolean p(long n){
		if(n<2)
			return false;
		for(long i=2;i*i<=n;i++)
			if(n%i==0)
				return false;
		return true;
	}
}

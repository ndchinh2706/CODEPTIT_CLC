import java.util.*;
import java.io.*;
import java.math.BigInteger;
public class Main{
	public static void main(String[] a) throws IOException{
		BigInteger[] f=new BigInteger[101];
		f[0]=BigInteger.ONE;
		for(int i=1;i<=100;i++){
			BigInteger x=BigInteger.valueOf(i);
			f[i]=f[i-1].divide(f[i-1].gcd(x)).multiply(x);
		}
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			in.nextToken();
			o.append(f[(int)in.nval]).append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	static long hcn(long[] h,int n){
		int[] k=new int[n+1];
		int p=0;
		long r=0;
		for(int i=0;i<=n;i++){
			long v=i==n?-1:h[i];
			while(p>0&&h[k[p-1]]>=v){
				long x=h[k[--p]];
				int l=p==0?-1:k[p-1];
				r=Math.max(r,x*(i-l-1));
			}
			k[p++]=i;
		}
		return r;
	}
	public static void main(String[] args) throws IOException{
		DataInputStream in=new DataInputStream(new BufferedInputStream(System.in,1<<16));
		long m=doc(in);
		int n=(int)doc(in);
		long[] a=new long[n],b=new long[n];
		for(int i=0;i<n;i++){
			a[i]=doc(in);
			b[i]=m-a[i];
		}
		System.out.println(Math.max(hcn(a,n),hcn(b,n)));
	}
	static long doc(DataInputStream in) throws IOException{
		int c=in.read();
		while(c!='-'&&(c<'0'||c>'9'))
			c=in.read();
		boolean am=c=='-';
		if(am)
			c=in.read();
		long x=0;
		while(c>='0'&&c<='9'){
			x=x*10+c-'0';
			c=in.read();
		}
		return am?-x:x;
	}
}

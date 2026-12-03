import java.util.*;
import java.io.*;
public class Main{
	static InputStream in=System.in;
	static byte[] b=new byte[1<<16];
	static int l,p;
	static int rb() throws IOException{
		if(p==l){
			l=in.read(b,0,b.length);
			p=0;
			if(l<=0)
				return -1;
		}
		return b[p++];
	}
	static long rd() throws IOException{
		int c=rb();
		while(c!=-1&&(c<'0'||c>'9'))
			c=rb();
		long r=0;
		while(c>='0'&&c<='9'){
			r=r*10+c-'0';
			c=rb();
		}
		return r;
	}
	public static void main(String[] a) throws IOException{
		int t=(int)rd();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			int n=(int)rd(),k=0;
			long p=-1;
			for(int i=0;i<n;i++){
				long x=rd();
				if(k==0&&i>0&&x<p)
					k=i;
				p=x;
			}
			o.append(k).append("\n");
		}
		System.out.print(o);
	}
}

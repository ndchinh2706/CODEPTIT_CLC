import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		int M=2000001;
		int[] p=new int[M];
		for(int i=2;i<M;i++)
			if(p[i]==0)
				for(int j=i;j<M;j+=i)
					if(p[j]==0)
						p[j]=i;
		DataInputStream in=new DataInputStream(new BufferedInputStream(System.in,1<<16));
		int n=ri(in);
		long s=0;
		for(int k=0;k<n;k++){
			int x=ri(in);
			while(x>1){
				s+=p[x];
				x/=p[x];
			}
		}
		System.out.println(s);
	}
	static int ri(DataInputStream in) throws IOException{
		int r=0,b=in.read();
		while(b<'0')
			b=in.read();
		while(b>='0'){
			r=r*10+b-'0';
			b=in.read();
		}
		return r;
	}
}

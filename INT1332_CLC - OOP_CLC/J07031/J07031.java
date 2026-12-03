import java.util.*;
import java.io.*;
public class Main{
	static boolean[] doc(String f) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new FileInputStream(f));
		ArrayList<Integer> a=(ArrayList<Integer>)in.readObject();
		boolean[] c=new boolean[1000001];
		for(int x:a)
			c[x]=true;
		return c;
	}
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		boolean[] a=doc("DATA1.in"),b=doc("DATA2.in");
		int N=1000001;
		boolean[] p=new boolean[N];
		Arrays.fill(p,true);
		p[0]=p[1]=false;
		for(int i=2;(long)i*i<N;i++)
			if(p[i])
				for(int j=i*i;j<N;j+=i)
					p[j]=false;
		StringBuilder o=new StringBuilder();
		for(int n=2;n<500000;n++){
			int m=1000000-n;
			if(a[n]&&a[m]&&!b[n]&&!b[m]&&p[n]&&p[m])
				o.append(n).append(" ").append(m).append("\n");
		}
		System.out.print(o);
	}
}

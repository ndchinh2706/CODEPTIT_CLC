import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("DATA.in"));
		ArrayList<Integer> a=(ArrayList<Integer>)in.readObject();
		int N=1000001;
		int[] c=new int[N];
		for(int x:a)
			c[x]++;
		boolean[] p=new boolean[N];
		Arrays.fill(p,true);
		p[0]=p[1]=false;
		for(int i=2;(long)i*i<N;i++)
			if(p[i])
				for(int j=i*i;j<N;j+=i)
					p[j]=false;
		StringBuilder o=new StringBuilder();
		int k=0;
		for(int i=N-1;i>=2&&k<10;i--)
			if(p[i]&&c[i]>0){
				o.append(i).append(" ").append(c[i]).append("\n");
				k++;
			}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	static int[] doc(String f) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new BufferedInputStream(new FileInputStream(f)));
		ArrayList<Integer> a=(ArrayList<Integer>)in.readObject();
		int[] c=new int[10000];
		for(int x:a)
			c[x]++;
		return c;
	}
	static boolean tn(int x){
		String s=""+x;
		return new StringBuilder(s).reverse().toString().equals(s);
	}
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		int[] a=doc("DATA1.in"),b=doc("DATA2.in");
		boolean[] p=new boolean[10000];
		Arrays.fill(p,true);
		p[0]=p[1]=false;
		for(int i=2;i*i<10000;i++)
			if(p[i])
				for(int j=i*i;j<10000;j+=i)
					p[j]=false;
		StringBuilder o=new StringBuilder();
		for(int i=2;i<10000;i++)
			if(p[i]&&a[i]>0&&b[i]>0&&tn(i))
				o.append(i).append(" ").append(a[i]).append(" ").append(b[i]).append("\n");
		System.out.print(o);
	}
}

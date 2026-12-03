import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(new File("DAYSO.in"));
		int n=sc.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		ArrayList<String> r=new ArrayList<String>();
		for(int m=1;m<(1<<n);m++){
			if(Integer.bitCount(m)<2)
				continue;
			StringBuilder s=new StringBuilder();
			int p=-1;
			boolean ok=true;
			for(int i=0;i<n&&ok;i++)
				if((m>>i&1)==1){
					if(p>=0&&a[i]<=p)
						ok=false;
					p=a[i];
					s.append(s.length()>0?" ":"").append(a[i]);
				}
			if(ok)
				r.add(s.toString());
		}
		Collections.sort(r);
		StringBuilder o=new StringBuilder();
		for(String s:r)
			o.append(s).append("\n");
		System.out.print(o);
	}
}

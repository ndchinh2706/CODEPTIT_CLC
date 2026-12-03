import java.util.*;
import java.io.*;
public class Main{
	static class IntSet{
		private TreeSet<Integer> t=new TreeSet<Integer>();
		public IntSet(){
		}
		public IntSet(int[] a){
			for(int x:a)
				t.add(x);
		}
		public IntSet intersection(IntSet o){
			IntSet r=new IntSet();
			for(int x:t)
				if(o.t.contains(x))
					r.t.add(x);
			return r;
		}
		public String toString(){
			StringBuilder b=new StringBuilder();
			for(int x:t)
				b.append(b.length()>0?" ":"").append(x);
			return b.toString();
		}
	}
	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(new File("DATA.in"));
		int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
		for(int i = 0; i<n; i++) a[i] = sc.nextInt();
		for(int i = 0; i<m; i++) b[i] = sc.nextInt();
		IntSet s1 = new IntSet(a);
		IntSet s2 = new IntSet(b);
		IntSet s3 = s1.intersection(s2);
		System.out.println(s3);
	}
}

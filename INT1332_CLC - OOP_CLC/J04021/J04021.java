import java.util.*;
public class Main{
	static class IntSet{
		private TreeSet<Integer> s=new TreeSet<Integer>();
		public IntSet(){
		}
		public IntSet(int[] a){
			for(int x:a)
				s.add(x);
		}
		public IntSet union(IntSet o){
			IntSet r=new IntSet();
			r.s.addAll(s);
			r.s.addAll(o.s);
			return r;
		}
		public IntSet intersection(IntSet o){
			IntSet r=new IntSet();
			r.s.addAll(s);
			r.s.retainAll(o.s);
			return r;
		}
		public String toString(){
			StringBuilder b=new StringBuilder();
			for(int x:s)
				b.append(b.length()>0?" ":"").append(x);
			return b.toString();
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
		for(int i = 0; i<n; i++) a[i] = sc.nextInt();
		for(int i = 0; i<m; i++) b[i] = sc.nextInt();
		IntSet s1 = new IntSet(a);
		IntSet s2 = new IntSet(b);
		IntSet s3 = s1.union(s2);
		System.out.println(s3);
	}
}

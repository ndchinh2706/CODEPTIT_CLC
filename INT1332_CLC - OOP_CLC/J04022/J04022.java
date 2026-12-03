import java.util.*;
public class Main{
	static class WordSet{
		private TreeSet<String> s=new TreeSet<String>();
		public WordSet(){
		}
		public WordSet(String x){
			StringTokenizer st=new StringTokenizer(x.toLowerCase());
			while(st.hasMoreTokens())
				s.add(st.nextToken());
		}
		public WordSet union(WordSet o){
			WordSet r=new WordSet();
			r.s.addAll(s);
			r.s.addAll(o.s);
			return r;
		}
		public WordSet intersection(WordSet o){
			WordSet r=new WordSet();
			r.s.addAll(s);
			r.s.retainAll(o.s);
			return r;
		}
		public String toString(){
			StringBuilder b=new StringBuilder();
			for(String x:s)
				b.append(b.length()>0?" ":"").append(x);
			return b.toString();
		}
	}
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		WordSet s1 = new WordSet(in.nextLine());
		WordSet s2 = new WordSet(in.nextLine());
		System.out.println(s1.union(s2));
		System.out.println(s1.intersection(s2));
	}
}

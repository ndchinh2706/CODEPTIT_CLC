import java.util.*;
import java.io.*;
public class Main{
	static class WordSet{
		private TreeSet<String> t=new TreeSet<String>();
		public WordSet(){
		}
		public WordSet(String f) throws IOException{
			Scanner sc=new Scanner(new File(f));
			while(sc.hasNext())
				t.add(sc.next().toLowerCase());
		}
		public WordSet union(WordSet o){
			WordSet r=new WordSet();
			r.t.addAll(t);
			r.t.addAll(o.t);
			return r;
		}
		public WordSet intersection(WordSet o){
			WordSet r=new WordSet();
			r.t.addAll(t);
			r.t.retainAll(o.t);
			return r;
		}
		public String toString(){
			StringBuilder b=new StringBuilder();
			for(String s:t)
				b.append(b.length()>0?" ":"").append(s);
			return b.toString();
		}
	}
	public static void main(String[] args) throws IOException {
		WordSet s1 = new WordSet("DATA1.in");
		WordSet s2 = new WordSet("DATA2.in");
		System.out.println(s1.union(s2));
		System.out.println(s1.intersection(s2));
	}
}

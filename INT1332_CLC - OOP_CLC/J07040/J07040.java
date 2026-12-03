import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("NHIPHAN.in"));
		ArrayList<String> l=(ArrayList<String>)in.readObject();
		HashSet<String> h=new HashSet<String>();
		for(String s:l)
			for(String w:s.trim().split("\\s+"))
				if(!w.isEmpty())
					h.add(w.toLowerCase());
		Scanner sc=new Scanner(new File("VANBAN.in"));
		LinkedHashSet<String> r=new LinkedHashSet<String>();
		while(sc.hasNext()){
			String w=sc.next().toLowerCase();
			if(h.contains(w))
				r.add(w);
		}
		StringBuilder o=new StringBuilder();
		for(String w:r)
			o.append(w).append("\n");
		System.out.print(o);
	}
}

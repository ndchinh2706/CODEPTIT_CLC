import java.util.*;
import java.io.*;
class Pair implements Serializable,Comparable<Pair>{
	private int first,second;
	public Pair(int first,int second){
		this.first=first;
		this.second=second;
	}
	public int getFirst(){
		return first;
	}
	public int getSecond(){
		return second;
	}
	public int compareTo(Pair o){
		return first-o.first;
	}
	public String toString(){
		return "("+first+", "+second+")";
	}
}
class Doc extends ObjectInputStream{
	public Doc(InputStream in) throws IOException{
		super(in);
	}
	protected ObjectStreamClass readClassDescriptor() throws IOException,ClassNotFoundException{
		ObjectStreamClass d=super.readClassDescriptor();
		if(d.getName().endsWith("Pair"))
			return ObjectStreamClass.lookup(Pair.class);
		return d;
	}
}
public class Main{
	static boolean ok(Pair p){
		int x=p.getFirst(),y=p.getSecond();
		if(x>=y)
			return false;
		while(y!=0){
			int r=x%y;
			x=y;
			y=r;
		}
		return x==1;
	}
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		Doc in=new Doc(new BufferedInputStream(new FileInputStream("DATA.in")));
		ArrayList<Pair> a=(ArrayList<Pair>)in.readObject();
		Collections.sort(a);
		HashSet<String> h=new HashSet<String>();
		StringBuilder o=new StringBuilder();
		for(Pair p:a)
			if(ok(p)&&h.add(p.toString()))
				o.append(p).append("\n");
		System.out.print(o);
	}
}

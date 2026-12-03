import java.util.*;
import java.io.*;
class ThoiGian implements Comparable<ThoiGian>{
	private int h,m,s;
	public ThoiGian(int h,int m,int s){
		this.h=h;
		this.m=m;
		this.s=s;
	}
	public int compareTo(ThoiGian o){
		return Integer.compare(h*3600+m*60+s,o.h*3600+o.m*60+o.s);
	}
	public String toString(){
		return h+" "+m+" "+s;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		StreamTokenizer st=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		st.nextToken();
		int n=(int)st.nval;
		ArrayList<ThoiGian> a=new ArrayList<ThoiGian>();
		for(int i=0;i<n;i++){
			int[] x=new int[3];
			for(int j=0;j<3;j++){
				st.nextToken();
				x[j]=(int)st.nval;
			}
			a.add(new ThoiGian(x[0],x[1],x[2]));
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(ThoiGian x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

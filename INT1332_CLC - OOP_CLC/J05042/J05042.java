import java.util.*;
import java.io.*;
class SinhVien implements Comparable<SinhVien>{
	private String ten;
	private long c,t;
	public SinhVien(String ten,long c,long t){
		this.ten=ten;
		this.c=c;
		this.t=t;
	}
	public int compareTo(SinhVien o){
		if(c!=o.c)
			return Long.compare(o.c,c);
		if(t!=o.t)
			return Long.compare(t,o.t);
		return ten.compareTo(o.ten);
	}
	public String toString(){
		return ten+" "+c+" "+t;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=0;i<n;i++){
			String s=br.readLine().trim();
			StringTokenizer st=new StringTokenizer(br.readLine());
			a.add(new SinhVien(s,Long.parseLong(st.nextToken()),Long.parseLong(st.nextToken())));
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

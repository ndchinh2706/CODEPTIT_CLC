import java.util.*;
import java.io.*;
class MonHoc implements Comparable<MonHoc>{
	private String ma,ten,tc,lt,th;
	public MonHoc(String ma,String ten,String tc,String lt,String th){
		this.ma=ma;
		this.ten=ten;
		this.tc=tc;
		this.lt=lt;
		this.th=th;
	}
	public boolean online(){
		return th.equals("Truc tuyen")||th.endsWith(".ptit.edu.vn");
	}
	public int compareTo(MonHoc o){
		return ma.compareTo(o.ma);
	}
	public String toString(){
		return ma+" "+ten+" "+tc+" "+lt+" "+th;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("MONHOC.in"));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<MonHoc> a=new ArrayList<MonHoc>();
		for(int i=0;i<n;i++){
			MonHoc x=new MonHoc(br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim());
			if(x.online())
				a.add(x);
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(MonHoc x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

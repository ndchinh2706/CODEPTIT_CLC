import java.util.*;
import java.io.*;
class HoaDon{
	private String ma,ten;
	private long sl,gia,ck;
	public HoaDon(String ma,String ten,long sl,long gia,long ck){
		this.ma=ma;
		this.ten=ten;
		this.sl=sl;
		this.gia=gia;
		this.ck=ck;
	}
	public long getTien(){
		return sl*gia-ck;
	}
	public String toString(){
		return ma+" "+ten+" "+sl+" "+gia+" "+ck+" "+getTien();
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<HoaDon> a=new ArrayList<HoaDon>();
		for(int i=0;i<n;i++){
			String m=br.readLine().trim(),t=br.readLine().trim();
			long s=Long.parseLong(br.readLine().trim()),g=Long.parseLong(br.readLine().trim()),c=Long.parseLong(br.readLine().trim());
			a.add(new HoaDon(m,t,s,g,c));
		}
		Collections.sort(a,new Comparator<HoaDon>(){
			public int compare(HoaDon x,HoaDon y){
				return Long.compare(y.getTien(),x.getTien());
			}
		});
		StringBuilder o=new StringBuilder();
		for(HoaDon x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

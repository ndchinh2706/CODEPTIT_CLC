import java.util.*;
import java.io.*;
class KhachHang{
	private String ma,ten;
	private long tien;
	public KhachHang(int i,String ten,int cu,int moi){
		ma=String.format("KH%02d",i);
		this.ten=ten;
		int x=moi-cu;
		double s;
		if(x<=50)
			s=x*100*1.02;
		else if(x<=100)
			s=(5000+(x-50)*150)*1.03;
		else
			s=(12500+(x-100)*200)*1.05;
		tien=Math.round(s);
	}
	public long getTien(){
		return tien;
	}
	public String toString(){
		return ma+" "+ten+" "+tien;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<KhachHang> a=new ArrayList<KhachHang>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim();
			int x=Integer.parseInt(br.readLine().trim()),y=Integer.parseInt(br.readLine().trim());
			a.add(new KhachHang(i,t,x,y));
		}
		Collections.sort(a,new Comparator<KhachHang>(){
			public int compare(KhachHang x,KhachHang y){
				return Long.compare(y.getTien(),x.getTien());
			}
		});
		StringBuilder o=new StringBuilder();
		for(KhachHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class KhachHang{
	private String ma,ten,phong;
	private long ngay,tien;
	public KhachHang(int i,String ten,String phong,String nhan,String tra,long dv){
		ma=String.format("KH%02d",i);
		this.ten=ten;
		this.phong=phong;
		ngay=d(tra)-d(nhan)+1;
		char c=phong.charAt(0);
		long g=c=='1'?25:c=='2'?34:c=='3'?50:80;
		tien=ngay*g+dv;
	}
	private static long d(String s){
		String[] x=s.split("/");
		Calendar c=new GregorianCalendar(Integer.parseInt(x[2]),Integer.parseInt(x[1])-1,Integer.parseInt(x[0]),12,0);
		return c.getTimeInMillis()/86400000L;
	}
	public long getTien(){
		return tien;
	}
	public String toString(){
		return ma+" "+ten+" "+phong+" "+ngay+" "+tien;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<KhachHang> a=new ArrayList<KhachHang>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim(),p=br.readLine().trim(),x=br.readLine().trim(),y=br.readLine().trim();
			a.add(new KhachHang(i,t,p,x,y,Long.parseLong(br.readLine().trim())));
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

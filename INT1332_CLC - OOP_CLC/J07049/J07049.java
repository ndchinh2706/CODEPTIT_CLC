import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
class SanPham{
	private String ma,ten;
	private long gia,bh;
	public SanPham(String ma,String ten,long gia,long bh){
		this.ma=ma;
		this.ten=ten;
		this.gia=gia;
		this.bh=bh;
	}
	public String getMa(){
		return ma;
	}
	public long getGia(){
		return gia;
	}
	public long getBh(){
		return bh;
	}
}
class KhachHang implements Comparable<KhachHang>{
	private String ma,ten,dc;
	private SanPham p;
	private long tien;
	private LocalDate het;
	public KhachHang(int i,String ten,String dc,SanPham p,long sl,String ngay){
		ma=String.format("KH%02d",i);
		this.ten=ten;
		this.dc=dc;
		this.p=p;
		tien=sl*p.getGia();
		het=LocalDate.parse(ngay,DateTimeFormatter.ofPattern("d/M/yyyy")).plusMonths(p.getBh());
	}
	public int compareTo(KhachHang o){
		int c=het.compareTo(o.het);
		return c!=0?c:ma.compareTo(o.ma);
	}
	public String toString(){
		return ma+" "+ten+" "+dc+" "+p.getMa()+" "+tien+" "+het.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("MUAHANG.in"));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,SanPham> h=new HashMap<String,SanPham>();
		for(int i=0;i<n;i++){
			SanPham x=new SanPham(br.readLine().trim(),br.readLine().trim(),Long.parseLong(br.readLine().trim()),Long.parseLong(br.readLine().trim()));
			h.put(x.getMa(),x);
		}
		int m=Integer.parseInt(br.readLine().trim());
		ArrayList<KhachHang> a=new ArrayList<KhachHang>();
		for(int i=1;i<=m;i++){
			String t=br.readLine().trim(),d=br.readLine().trim(),p=br.readLine().trim();
			long sl=Long.parseLong(br.readLine().trim());
			a.add(new KhachHang(i,t,d,h.get(p),sl,br.readLine().trim()));
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(KhachHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

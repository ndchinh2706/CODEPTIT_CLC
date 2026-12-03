import java.util.*;
import java.io.*;
class KhachHang{
	private String ma,ten,gt,ns,dc;
	public KhachHang(int i,String ten,String gt,String ns,String dc){
		ma=String.format("KH%03d",i);
		this.ten=ten;
		this.gt=gt;
		this.ns=ns;
		this.dc=dc;
	}
	public String getMa(){
		return ma;
	}
	public String getTen(){
		return ten;
	}
	public String getDc(){
		return dc;
	}
}
class MatHang{
	private String ma,ten,dv;
	private long mua,ban;
	public MatHang(int i,String ten,String dv,long mua,long ban){
		ma=String.format("MH%03d",i);
		this.ten=ten;
		this.dv=dv;
		this.mua=mua;
		this.ban=ban;
	}
	public String getMa(){
		return ma;
	}
	public String getTen(){
		return ten;
	}
	public String getDv(){
		return dv;
	}
	public long getMua(){
		return mua;
	}
	public long getBan(){
		return ban;
	}
}
class HoaDon{
	private String ma;
	private KhachHang k;
	private MatHang h;
	private long sl;
	public HoaDon(int i,KhachHang k,MatHang h,long sl){
		ma=String.format("HD%03d",i);
		this.k=k;
		this.h=h;
		this.sl=sl;
	}
	public String toString(){
		return ma+" "+k.getTen()+" "+k.getDc()+" "+h.getTen()+" "+h.getDv()+" "+h.getMua()+" "+h.getBan()+" "+sl+" "+sl*h.getBan();
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("KH.in"));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,KhachHang> mk=new HashMap<String,KhachHang>();
		for(int i=1;i<=n;i++){
			KhachHang x=new KhachHang(i,br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim());
			mk.put(x.getMa(),x);
		}
		br=new BufferedReader(new FileReader("MH.in"));
		int m=Integer.parseInt(br.readLine().trim());
		HashMap<String,MatHang> mh=new HashMap<String,MatHang>();
		for(int i=1;i<=m;i++){
			MatHang x=new MatHang(i,br.readLine().trim(),br.readLine().trim(),Long.parseLong(br.readLine().trim()),Long.parseLong(br.readLine().trim()));
			mh.put(x.getMa(),x);
		}
		br=new BufferedReader(new FileReader("HD.in"));
		int k=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=1;i<=k;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			o.append(new HoaDon(i,mk.get(st.nextToken()),mh.get(st.nextToken()),Long.parseLong(st.nextToken()))).append("\n");
		}
		System.out.print(o);
	}
}

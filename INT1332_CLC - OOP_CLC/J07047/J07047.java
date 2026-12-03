import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;
class LoaiPhong{
	private String kh,ten;
	private double gia,phi;
	public LoaiPhong(String s){
		StringTokenizer st=new StringTokenizer(s);
		kh=st.nextToken();
		ten=st.nextToken();
		gia=Double.parseDouble(st.nextToken());
		phi=Double.parseDouble(st.nextToken());
	}
	public String getKh(){
		return kh;
	}
	public double getGia(){
		return gia;
	}
	public double getPhi(){
		return phi;
	}
}
class Khach implements Comparable<Khach>{
	private String ma,ten,phong;
	private long ngay;
	private double tien;
	public Khach(int i,String ten,String phong,String a,String b,LoaiPhong l){
		ma=String.format("KH%02d",i);
		this.ten=ten;
		this.phong=phong;
		DateTimeFormatter f=DateTimeFormatter.ofPattern("d/M/yyyy");
		ngay=ChronoUnit.DAYS.between(LocalDate.parse(a,f),LocalDate.parse(b,f));
		long d=Math.max(ngay,1);
		double g=ngay<10?0:ngay<20?0.02:ngay<30?0.04:0.06;
		tien=d*l.getGia()*(1+l.getPhi())*(1-g);
	}
	public int compareTo(Khach o){
		return Long.compare(o.ngay,ngay);
	}
	public String toString(){
		return ma+" "+ten+" "+phong+" "+ngay+" "+String.format(Locale.US,"%.2f",tien);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("DATA.in"));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,LoaiPhong> h=new HashMap<String,LoaiPhong>();
		for(int i=0;i<n;i++){
			LoaiPhong x=new LoaiPhong(br.readLine().trim());
			h.put(x.getKh(),x);
		}
		int m=Integer.parseInt(br.readLine().trim());
		ArrayList<Khach> a=new ArrayList<Khach>();
		for(int i=1;i<=m;i++){
			String t=br.readLine().trim(),p=br.readLine().trim();
			a.add(new Khach(i,t,p,br.readLine().trim(),br.readLine().trim(),h.get(""+p.charAt(2))));
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(Khach x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

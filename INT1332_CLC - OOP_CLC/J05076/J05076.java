import java.util.*;
import java.io.*;
class MatHang{
	private String ma,ten,loai;
	public MatHang(String ma,String ten,String loai){
		this.ma=ma;
		this.ten=ten;
		this.loai=loai;
	}
	public String getMa(){
		return ma;
	}
	public String getTen(){
		return ten;
	}
	public int getLai(){
		return loai.equals("A")?8:loai.equals("B")?5:2;
	}
}
class GiaoDich{
	private MatHang h;
	private long nhap,xuat;
	public GiaoDich(MatHang h,long sn,long dg,long sx){
		this.h=h;
		nhap=sn*dg;
		xuat=sx*dg*(100+h.getLai())/100;
	}
	public String toString(){
		return h.getMa()+" "+h.getTen()+" "+nhap+" "+xuat;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,MatHang> m=new HashMap<String,MatHang>();
		for(int i=0;i<n;i++){
			MatHang x=new MatHang(br.readLine().trim(),br.readLine().trim(),br.readLine().trim());
			m.put(x.getMa(),x);
		}
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			StringTokenizer st=new StringTokenizer(br.readLine());
			MatHang h=m.get(st.nextToken());
			o.append(new GiaoDich(h,Long.parseLong(st.nextToken()),Long.parseLong(st.nextToken()),Long.parseLong(st.nextToken()))).append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class GiaoVien{
	private String ma,ten,mx;
	private double tong;
	public GiaoVien(int i,String ten,String mx,double th,double cm){
		ma=String.format("GV%02d",i);
		this.ten=ten;
		this.mx=mx;
		char u=mx.charAt(1);
		tong=th*2+cm+(u=='1'?2:u=='2'?1.5:u=='3'?1:0);
	}
	public double getTong(){
		return tong;
	}
	public String toString(){
		char m=mx.charAt(0);
		return ma+" "+ten+" "+(m=='A'?"TOAN":m=='B'?"LY":"HOA")+" "+String.format(Locale.US,"%.1f",tong)+" "+(tong>=18?"TRUNG TUYEN":"LOAI");
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<GiaoVien> a=new ArrayList<GiaoVien>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim(),m=br.readLine().trim();
			double x=Double.parseDouble(br.readLine().trim()),y=Double.parseDouble(br.readLine().trim());
			a.add(new GiaoVien(i,t,m,x,y));
		}
		Collections.sort(a,new Comparator<GiaoVien>(){
			public int compare(GiaoVien x,GiaoVien y){
				return Double.compare(y.getTong(),x.getTong());
			}
		});
		StringBuilder o=new StringBuilder();
		for(GiaoVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

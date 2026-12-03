import java.util.*;
import java.io.*;
class SinhVien implements Comparable<SinhVien>{
	private String ma,ten,lop;
	private double a,b,c;
	public SinhVien(String ma,String ten,String lop,double a,double b,double c){
		this.ma=ma;
		this.ten=ten;
		this.lop=lop;
		this.a=a;
		this.b=b;
		this.c=c;
	}
	public int compareTo(SinhVien o){
		int c=ten.compareTo(o.ten);
		return c!=0?c:ma.compareTo(o.ma);
	}
	public String toString(){
		return ma+" "+ten+" "+lop+" "+String.format(Locale.US,"%.1f %.1f %.1f",a,b,c);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=0;i<n;i++){
			String m=br.readLine().trim(),t=br.readLine().trim(),l=br.readLine().trim();
			double x=Double.parseDouble(br.readLine().trim()),y=Double.parseDouble(br.readLine().trim()),z=Double.parseDouble(br.readLine().trim());
			a.add(new SinhVien(m,t,l,x,y,z));
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++)
			o.append(i+1).append(" ").append(a.get(i)).append("\n");
		System.out.print(o);
	}
}

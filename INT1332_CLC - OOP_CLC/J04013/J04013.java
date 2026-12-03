import java.util.*;
import java.io.*;
class ThiSinh{
	private String ma,ten;
	private double toan,ly,hoa;
	public ThiSinh(String ma,String ten,double toan,double ly,double hoa){
		this.ma=ma;
		this.ten=ten;
		this.toan=toan;
		this.ly=ly;
		this.hoa=hoa;
	}
	private static String f(double x){
		return x==Math.floor(x)?String.valueOf((long)x):String.format(Locale.US,"%.1f",x);
	}
	public String toString(){
		String k=ma.substring(0,3);
		double u=k.equals("KV1")?0.5:k.equals("KV2")?1:2.5;
		double s=toan*2+ly+hoa;
		return ma+" "+ten+" "+f(u)+" "+f(s)+" "+(s+u>=24?"TRUNG TUYEN":"TRUOT");
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String m=br.readLine().trim(),t=br.readLine().trim();
		double a=Double.parseDouble(br.readLine().trim()),b=Double.parseDouble(br.readLine().trim()),c=Double.parseDouble(br.readLine().trim());
		System.out.println(new ThiSinh(m,t,a,b,c));
	}
}

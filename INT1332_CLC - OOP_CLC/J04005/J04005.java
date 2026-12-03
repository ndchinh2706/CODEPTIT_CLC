import java.util.*;
import java.io.*;
class ThiSinh{
	private String ten,ns;
	private double d1,d2,d3,tong;
	public ThiSinh(String ten,String ns,double d1,double d2,double d3){
		this.ten=ten;
		this.ns=ns;
		this.d1=d1;
		this.d2=d2;
		this.d3=d3;
		tong=d1+d2+d3;
	}
	public String toString(){
		return ten+" "+ns+" "+String.format(Locale.US,"%.1f",tong);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String t=br.readLine().trim(),n=br.readLine().trim();
		double a=Double.parseDouble(br.readLine().trim()),b=Double.parseDouble(br.readLine().trim()),c=Double.parseDouble(br.readLine().trim());
		System.out.println(new ThiSinh(t,n,a,b,c));
	}
}

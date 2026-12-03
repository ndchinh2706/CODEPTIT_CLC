import java.util.*;
import java.io.*;
class ThiSinh{
	private int ma;
	private String ten,ns;
	private long tong;
	public ThiSinh(int ma,String ten,String ns,double a,double b,double c){
		this.ma=ma;
		this.ten=ten;
		this.ns=ns;
		tong=Math.round((a+b+c)*10);
	}
	public long getTong(){
		return tong;
	}
	public String toString(){
		return ma+" "+ten+" "+ns+" "+tong/10+"."+tong%10;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<ThiSinh> a=new ArrayList<ThiSinh>();
		long m=-1;
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim(),d=br.readLine().trim();
			double x=Double.parseDouble(br.readLine().trim()),y=Double.parseDouble(br.readLine().trim()),z=Double.parseDouble(br.readLine().trim());
			ThiSinh s=new ThiSinh(i,t,d,x,y,z);
			a.add(s);
			m=Math.max(m,s.getTong());
		}
		StringBuilder o=new StringBuilder();
		for(ThiSinh s:a)
			if(s.getTong()==m)
				o.append(s).append("\n");
		System.out.print(o);
	}
}

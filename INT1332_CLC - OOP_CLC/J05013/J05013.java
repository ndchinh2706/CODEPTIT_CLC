import java.util.*;
import java.io.*;
class ThiSinh{
	private String ma,ten;
	private double tb;
	public ThiSinh(int i,String ten,double lt,double th){
		ma=String.format("TS%02d",i);
		this.ten=ten;
		tb=(lt+th)/2;
	}
	public double getTb(){
		return tb;
	}
	public String toString(){
		String x=tb<5?"TRUOT":tb<8?"CAN NHAC":tb<=9.5?"DAT":"XUAT SAC";
		return ma+" "+ten+" "+String.format(Locale.US,"%.2f",tb)+" "+x;
	}
}
public class Main{
	static double d(String s){
		double x=Double.parseDouble(s.trim());
		return x>10?x/10:x;
	}
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<ThiSinh> a=new ArrayList<ThiSinh>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim();
			double x=d(br.readLine()),y=d(br.readLine());
			a.add(new ThiSinh(i,t,x,y));
		}
		Collections.sort(a,new Comparator<ThiSinh>(){
			public int compare(ThiSinh x,ThiSinh y){
				return Double.compare(y.getTb(),x.getTb());
			}
		});
		StringBuilder o=new StringBuilder();
		for(ThiSinh x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

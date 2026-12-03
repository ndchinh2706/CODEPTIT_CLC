import java.util.*;
import java.io.*;
class DonHang implements Comparable<DonHang>{
	private String ten,ma;
	private long gg,tt;
	public DonHang(String ten,String ma,long dg,long sl){
		this.ten=ten;
		this.ma=ma;
		gg=dg*sl*(ma.charAt(4)=='1'?50:30)/100;
		tt=dg*sl-gg;
	}
	public int compareTo(DonHang o){
		return ma.substring(1,4).compareTo(o.ma.substring(1,4));
	}
	public String toString(){
		return ten+" "+ma+" "+ma.substring(1,4)+" "+gg+" "+tt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<DonHang> a=new ArrayList<DonHang>();
		for(int i=0;i<n;i++)
			a.add(new DonHang(br.readLine().trim(),br.readLine().trim(),Long.parseLong(br.readLine().trim()),Long.parseLong(br.readLine().trim())));
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(DonHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

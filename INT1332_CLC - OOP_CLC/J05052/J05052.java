import java.util.*;
import java.io.*;
class DonHang{
	private String ten,ma;
	private long gg,tt;
	public DonHang(String ten,String ma,long dg,long sl){
		this.ten=ten;
		this.ma=ma;
		gg=dg*sl*(ma.charAt(4)=='1'?50:30)/100;
		tt=dg*sl-gg;
	}
	public String toString(){
		return ten+" "+ma+" "+ma.substring(1,4)+" "+gg+" "+tt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++)
			o.append(new DonHang(br.readLine().trim(),br.readLine().trim(),Long.parseLong(br.readLine().trim()),Long.parseLong(br.readLine().trim()))).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class ThiSinh{
	private String ma,ten;
	private int ut,tong;
	public ThiSinh(String ma,String ten,String a,String b,String c){
		this.ma=ma;
		this.ten=ten;
		String k=ma.substring(0,3);
		ut=k.equals("KV1")?5:k.equals("KV2")?10:25;
		tong=2*d(a)+d(b)+d(c);
	}
	static int d(String s){
		return (int)Math.round(Double.parseDouble(s)*10);
	}
	static String in(int x){
		return x%10==0?""+x/10:x/10+"."+x%10;
	}
	public String toString(){
		return ma+" "+ten+" "+in(ut)+" "+in(tong)+" "+(tong+ut>=240?"TRUNG TUYEN":"TRUOT");
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++)
			o.append(new ThiSinh(br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim())).append("\n");
		System.out.print(o);
	}
}

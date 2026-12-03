import java.util.*;
import java.io.*;
class ThiSinh implements Comparable<ThiSinh>{
	private String ma,ten;
	private int ut,xt;
	public ThiSinh(String ma,String ten,String a,String b,String c){
		this.ma=ma;
		this.ten=ten;
		String k=ma.substring(0,3);
		ut=k.equals("KV1")?5:k.equals("KV2")?10:25;
		xt=2*d(a)+d(b)+d(c)+ut;
	}
	static int d(String s){
		return (int)Math.round(Double.parseDouble(s)*10);
	}
	static String in(int x){
		return x%10==0?""+x/10:x/10+"."+x%10;
	}
	public int compareTo(ThiSinh o){
		return xt!=o.xt?o.xt-xt:ma.compareTo(o.ma);
	}
	public String toString(){
		return ma+" "+ten+" "+in(ut)+" "+in(xt)+" "+(xt>=240?"TRUNG TUYEN":"TRUOT");
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<ThiSinh> a=new ArrayList<ThiSinh>();
		for(int i=0;i<n;i++)
			a.add(new ThiSinh(br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(ThiSinh x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

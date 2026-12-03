import java.util.*;
import java.io.*;
class KhachHang implements Comparable<KhachHang>{
	private String ma,ten,gt,ns,dc,k;
	public KhachHang(int i,String ten,String gt,String ns,String dc){
		ma=String.format("KH%03d",i);
		StringBuilder s=new StringBuilder();
		for(String w:ten.trim().toLowerCase().split("\\s+"))
			s.append(s.length()>0?" ":"").append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
		this.ten=s.toString();
		this.gt=gt;
		String[] d=ns.trim().split("/");
		this.ns=String.format("%02d/%02d/%s",Integer.parseInt(d[0].trim()),Integer.parseInt(d[1].trim()),d[2].trim());
		k=d[2].trim()+String.format("%02d%02d",Integer.parseInt(d[1].trim()),Integer.parseInt(d[0].trim()));
		this.dc=dc;
	}
	public int compareTo(KhachHang o){
		return k.compareTo(o.k);
	}
	public String toString(){
		return ma+" "+ten+" "+gt+" "+dc+" "+ns;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<KhachHang> a=new ArrayList<KhachHang>();
		for(int i=1;i<=n;i++)
			a.add(new KhachHang(i,br.readLine(),br.readLine().trim(),br.readLine(),br.readLine().trim()));
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(KhachHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

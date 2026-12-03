import java.util.*;
import java.io.*;
class KhachHang implements Comparable<KhachHang>{
	private String ma;
	private long hs,tt,pt;
	public KhachHang(int i,String l,long c,long m){
		ma=String.format("KH%02d",i);
		hs=l.equals("KD")?3:l.equals("NN")?5:l.equals("TT")?4:2;
		long d=m-c;
		tt=d*hs*550;
		pt=d<50?0:d<=100?(tt*35+50)/100:tt;
	}
	public int compareTo(KhachHang o){
		return Long.compare(o.tt+o.pt,tt+pt);
	}
	public String toString(){
		return ma+" "+hs+" "+tt+" "+pt+" "+(tt+pt);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<KhachHang> a=new ArrayList<KhachHang>();
		for(int i=1;i<=n;i++)
			a.add(new KhachHang(i,br.readLine().trim(),Long.parseLong(br.readLine().trim()),Long.parseLong(br.readLine().trim())));
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(KhachHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

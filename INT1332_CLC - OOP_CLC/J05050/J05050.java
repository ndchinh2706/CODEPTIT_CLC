import java.util.*;
import java.io.*;
class KhachHang{
	private String ma;
	private long hs,tt,pt;
	public KhachHang(int i,String l,long c,long m){
		ma=String.format("KH%02d",i);
		hs=l.equals("KD")?3:l.equals("NN")?5:l.equals("TT")?4:2;
		long d=m-c;
		tt=d*hs*550;
		pt=d<50?0:d<=100?(tt*35+50)/100:tt;
	}
	public String toString(){
		return ma+" "+hs+" "+tt+" "+pt+" "+(tt+pt);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=1;i<=n;i++)
			o.append(new KhachHang(i,br.readLine().trim(),Long.parseLong(br.readLine().trim()),Long.parseLong(br.readLine().trim()))).append("\n");
		System.out.print(o);
	}
}

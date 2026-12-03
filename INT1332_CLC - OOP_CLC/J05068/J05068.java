import java.util.*;
import java.io.*;
class DonHang implements Comparable<DonHang>{
	private String ma,hang;
	private long dg,thue,tt;
	public DonHang(String ma,long sl){
		this.ma=ma;
		char c=ma.charAt(0);
		String h=ma.substring(ma.length()-2);
		dg=c=='X'?128000:c=='D'?11200:9700;
		long p=c=='X'?30:c=='D'?35:20;
		hang=h.equals("BP")?"British Petro":h.equals("ES")?"Esso":h.equals("SH")?"Shell":h.equals("CA")?"Castrol":h.equals("MO")?"Mobil":"Trong Nuoc";
		thue=h.equals("TN")?0:dg*sl*p/1000;
		tt=dg*sl+thue;
	}
	public int compareTo(DonHang o){
		return Long.compare(o.tt,tt);
	}
	public String toString(){
		return ma+" "+hang+" "+dg+" "+thue+" "+tt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<DonHang> a=new ArrayList<DonHang>();
		for(int i=0;i<n;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			a.add(new DonHang(st.nextToken(),Long.parseLong(st.nextToken())));
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(DonHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

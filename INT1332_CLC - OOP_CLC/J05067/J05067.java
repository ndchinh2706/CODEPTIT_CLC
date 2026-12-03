import java.util.*;
import java.io.*;
class DonHang{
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
	public String toString(){
		return ma+" "+hang+" "+dg+" "+thue+" "+tt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			o.append(new DonHang(st.nextToken(),Long.parseLong(st.nextToken()))).append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class MatHang{
	private String ma,ten;
	private long ck,tt;
	public MatHang(String ma,String ten,long sl,long dg){
		this.ma=ma;
		this.ten=ten;
		long p=sl>10?5:sl>=8?2:sl>=5?1:0;
		ck=dg*sl*p/100;
		tt=dg*sl-ck;
	}
	public String toString(){
		return ma+" "+ten+" "+ck+" "+tt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,Integer> m=new HashMap<String,Integer>();
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++){
			String t=br.readLine().trim();
			long sl=Long.parseLong(br.readLine().trim()),dg=Long.parseLong(br.readLine().trim());
			String[] w=t.split("\\s+");
			String k=(w.length>1?""+w[0].charAt(0)+w[1].charAt(0):w[0].substring(0,2)).toUpperCase();
			int c=m.containsKey(k)?m.get(k)+1:1;
			m.put(k,c);
			o.append(new MatHang(k+String.format("%02d",c),t,sl,dg)).append("\n");
		}
		System.out.print(o);
	}
}

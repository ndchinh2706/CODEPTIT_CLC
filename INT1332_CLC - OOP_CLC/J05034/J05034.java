import java.util.*;
import java.io.*;
class SinhVien implements Comparable<SinhVien>{
	private int stt;
	private String ma,ten,lop,email,dn;
	public SinhVien(int stt,String ma,String ten,String lop,String email,String dn){
		this.stt=stt;
		this.ma=ma;
		this.ten=ten;
		this.lop=lop;
		this.email=email;
		this.dn=dn;
	}
	public String getDn(){
		return dn;
	}
	public int compareTo(SinhVien o){
		int c=ten.compareTo(o.ten);
		return c!=0?c:stt-o.stt;
	}
	public String toString(){
		return stt+" "+ma+" "+ten+" "+lop+" "+email+" "+dn;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=1;i<=n;i++)
			a.add(new SinhVien(i,br.readLine().trim(),br.readLine().trim().replaceAll("\\s+"," "),br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		Collections.sort(a);
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			String d=br.readLine().trim();
			for(SinhVien x:a)
				if(x.getDn().equals(d))
					o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

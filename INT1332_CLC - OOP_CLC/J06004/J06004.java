import java.util.*;
import java.io.*;
class SinhVien implements Comparable<SinhVien>{
	private String ma,ten,sdt,bt;
	private int nhom;
	public SinhVien(String ma,String ten,String sdt,int nhom){
		this.ma=ma;
		this.ten=ten;
		this.sdt=sdt;
		this.nhom=nhom;
	}
	public int getNhom(){
		return nhom;
	}
	public void setBt(String bt){
		this.bt=bt;
	}
	public int compareTo(SinhVien o){
		return ma.compareTo(o.ma);
	}
	public String toString(){
		return ma+" "+ten+" "+sdt+" "+nhom+" "+bt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());
		int n=Integer.parseInt(st.nextToken()),m=Integer.parseInt(st.nextToken());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=0;i<n;i++)
			a.add(new SinhVien(br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),Integer.parseInt(br.readLine().trim())));
		String[] b=new String[m+1];
		for(int i=1;i<=m;i++)
			b[i]=br.readLine().trim();
		for(SinhVien x:a)
			x.setBt(b[x.getNhom()]);
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

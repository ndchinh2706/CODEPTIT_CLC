import java.util.*;
import java.io.*;
class SinhVien implements Comparable<SinhVien>{
	private String ma,ten,sdt,bt;
	private int nhom;
	public SinhVien(String ma,String ten,String sdt){
		this.ma=ma;
		this.ten=ten;
		this.sdt=sdt;
	}
	public String getMa(){
		return ma;
	}
	public void setNhom(int nhom,String bt){
		this.nhom=nhom;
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
		BufferedReader br=new BufferedReader(new FileReader("SINHVIEN.in"));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		HashMap<String,SinhVien> h=new HashMap<String,SinhVien>();
		for(int i=0;i<n;i++){
			SinhVien x=new SinhVien(br.readLine().trim(),br.readLine().trim(),br.readLine().trim());
			a.add(x);
			h.put(x.getMa(),x);
		}
		br=new BufferedReader(new FileReader("BAITAP.in"));
		int m=Integer.parseInt(br.readLine().trim());
		String[] b=new String[m+1];
		for(int i=1;i<=m;i++)
			b[i]=br.readLine().trim();
		br=new BufferedReader(new FileReader("NHOM.in"));
		String s;
		while((s=br.readLine())!=null){
			StringTokenizer st=new StringTokenizer(s);
			if(!st.hasMoreTokens())
				continue;
			SinhVien x=h.get(st.nextToken());
			int k=Integer.parseInt(st.nextToken());
			x.setNhom(k,b[k]);
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

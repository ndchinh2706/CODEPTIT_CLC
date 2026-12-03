import java.util.*;
import java.io.*;
class SinhVien{
	private String ma,ten,sdt;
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
	public String toString(){
		return ma+" "+ten+" "+sdt;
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
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			int k=Integer.parseInt(br.readLine().trim());
			o.append("DANH SACH NHOM ").append(k).append(":\n");
			for(SinhVien x:a)
				if(x.getNhom()==k)
					o.append(x).append("\n");
			o.append("Bai tap dang ky: ").append(b[k]).append("\n");
		}
		System.out.print(o);
	}
}

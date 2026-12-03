import java.util.*;
import java.io.*;
class SinhVien{
	private String ma,ten,lop,email;
	public SinhVien(String ma,String ten,String lop,String email){
		this.ma=ma;
		this.ten=ten;
		this.lop=lop;
		this.email=email;
	}
	public String getLop(){
		return lop;
	}
	public String toString(){
		return ma+" "+ten+" "+lop+" "+email;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=0;i<n;i++)
			a.add(new SinhVien(br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			String l=br.readLine().trim();
			o.append("DANH SACH SINH VIEN KHOA ").append(l).append(":\n");
			for(SinhVien x:a)
				if(x.getLop().substring(1,3).equals(l.substring(2,4)))
					o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

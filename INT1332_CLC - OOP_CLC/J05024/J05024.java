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
	public boolean thuoc(String ng){
		String k=ng.equals("KE TOAN")?"DCKT":ng.equals("CONG NGHE THONG TIN")?"DCCN":ng.equals("AN TOAN THONG TIN")?"DCAT":ng.equals("VIEN THONG")?"DCVT":"DCDT";
		if(!ma.contains(k))
			return false;
		if((k.equals("DCCN")||k.equals("DCAT"))&&lop.startsWith("E"))
			return false;
		return true;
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
			String l=br.readLine().trim().replaceAll("\\s+"," ").toUpperCase();
			o.append("DANH SACH SINH VIEN NGANH ").append(l).append(":\n");
			for(SinhVien x:a)
				if(x.thuoc(l))
					o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

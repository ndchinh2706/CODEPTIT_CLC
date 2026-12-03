import java.util.*;
import java.io.*;
class SinhVien implements Comparable<SinhVien>{
	private String ma,ten,lop,email;
	public SinhVien(String ma,String ten,String lop,String email){
		this.ma=ma;
		this.ten=ten;
		this.lop=lop;
		this.email=email;
	}
	public int compareTo(SinhVien o){
		return ma.compareTo(o.ma);
	}
	public String toString(){
		return ma+" "+ten+" "+lop+" "+email;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		ArrayList<String> l=new ArrayList<String>();
		String s;
		while((s=br.readLine())!=null)
			if(!s.trim().isEmpty())
				l.add(s.trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=0;i+3<l.size();i+=4)
			a.add(new SinhVien(l.get(i),l.get(i+1),l.get(i+2),l.get(i+3)));
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class SinhVien{
	private String ma,ten,lop,ns;
	private double gpa;
	public SinhVien(int i,String ten,String lop,String ns,double gpa){
		ma=String.format("B20DCCN%03d",i);
		StringBuilder s=new StringBuilder();
		for(String w:ten.trim().toLowerCase().split("\\s+"))
			s.append(s.length()>0?" ":"").append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
		this.ten=s.toString();
		this.lop=lop;
		String[] d=ns.split("/");
		this.ns=String.format("%02d/%02d/%s",Integer.parseInt(d[0].trim()),Integer.parseInt(d[1].trim()),d[2].trim());
		this.gpa=gpa;
	}
	public String toString(){
		return ma+" "+ten+" "+lop+" "+ns+" "+String.format(Locale.US,"%.2f",gpa);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("SINHVIEN.in"));
		int n=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=1;i<=n;i++)
			o.append(new SinhVien(i,br.readLine(),br.readLine().trim(),br.readLine().trim(),Double.parseDouble(br.readLine().trim()))).append("\n");
		System.out.print(o);
	}
}

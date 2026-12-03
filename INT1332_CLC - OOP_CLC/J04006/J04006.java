import java.util.*;
import java.io.*;
class SinhVien{
	private String ma,ten,lop,ns;
	private float gpa;
	public SinhVien(){
		ma=ten=lop=ns="";
		gpa=0;
	}
	public void nhap(BufferedReader br) throws IOException{
		ma="B20DCCN001";
		ten=br.readLine().trim();
		lop=br.readLine().trim();
		String[] d=br.readLine().trim().split("/");
		ns=(d[0].length()<2?"0":"")+d[0]+"/"+(d[1].length()<2?"0":"")+d[1]+"/"+d[2];
		gpa=Float.parseFloat(br.readLine().trim());
	}
	public String toString(){
		return ma+" "+ten+" "+lop+" "+ns+" "+String.format(Locale.US,"%.2f",gpa);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		SinhVien s=new SinhVien();
		s.nhap(br);
		System.out.println(s);
	}
}

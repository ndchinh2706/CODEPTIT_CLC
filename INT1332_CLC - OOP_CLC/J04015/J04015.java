import java.util.*;
import java.io.*;
class GiaoVien{
	private String ma,ten;
	private long luong;
	public GiaoVien(String ma,String ten,long luong){
		this.ma=ma;
		this.ten=ten;
		this.luong=luong;
	}
	public String toString(){
		String c=ma.substring(0,2);
		int b=Integer.parseInt(ma.substring(2));
		long p=c.equals("HT")?2000000:c.equals("HP")?900000:500000;
		return ma+" "+ten+" "+b+" "+p+" "+(luong*b+p);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String m=br.readLine().trim(),t=br.readLine().trim();
		System.out.println(new GiaoVien(m,t,Long.parseLong(br.readLine().trim())));
	}
}

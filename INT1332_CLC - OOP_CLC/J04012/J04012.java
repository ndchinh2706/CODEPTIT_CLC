import java.util.*;
import java.io.*;
class NhanVien{
	private String ma,ten,cv;
	private long luong,ngay;
	public NhanVien(String ten,long luong,long ngay,String cv){
		ma="NV01";
		this.ten=ten;
		this.luong=luong;
		this.ngay=ngay;
		this.cv=cv;
	}
	public String toString(){
		long l=luong*ngay,t=ngay>=25?l/5:ngay>=22?l/10:0;
		long p=cv.equals("GD")?250000:cv.equals("PGD")?200000:cv.equals("TP")?180000:150000;
		return ma+" "+ten+" "+l+" "+t+" "+p+" "+(l+t+p);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String t=br.readLine().trim();
		long l=Long.parseLong(br.readLine().trim()),n=Long.parseLong(br.readLine().trim());
		System.out.println(new NhanVien(t,l,n,br.readLine().trim()));
	}
}

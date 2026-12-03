import java.util.*;
import java.io.*;
class NhanVien{
	private String ma,ten,cv;
	private long pc,l,tu;
	public NhanVien(int i,String ten,String cv,long lcb,long ngay){
		ma=String.format("NV%02d",i);
		this.ten=ten;
		this.cv=cv;
		pc=cv.equals("GD")?500:cv.equals("PGD")?400:cv.equals("TP")?300:cv.equals("KT")?250:100;
		l=lcb*ngay;
		double x=(pc+l)*2.0/3;
		tu=x<25000?Math.round(x/1000)*1000:25000;
	}
	public String getCv(){
		return cv;
	}
	public String toString(){
		return ma+" "+ten+" "+pc+" "+l+" "+tu+" "+(pc+l-tu);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<NhanVien> a=new ArrayList<NhanVien>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim(),c=br.readLine().trim();
			long l=Long.parseLong(br.readLine().trim()),d=Long.parseLong(br.readLine().trim());
			a.add(new NhanVien(i,t,c,l,d));
		}
		String k=br.readLine().trim();
		StringBuilder o=new StringBuilder();
		for(NhanVien x:a)
			if(x.getCv().equals(k))
				o.append(x).append("\n");
		System.out.print(o);
	}
}

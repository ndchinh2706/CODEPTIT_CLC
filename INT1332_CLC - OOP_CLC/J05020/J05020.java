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
	public String getMa(){
		return ma;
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
		Collections.sort(a,new Comparator<SinhVien>(){
			public int compare(SinhVien x,SinhVien y){
				int c=x.getLop().compareTo(y.getLop());
				return c!=0?c:x.getMa().compareTo(y.getMa());
			}
		});
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

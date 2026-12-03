import java.util.*;
import java.io.*;
class NhanVien{
	private String ma,ten;
	private long l,t,p;
	public NhanVien(int i,String ten,long luong,long ngay,String cv){
		ma=String.format("NV%02d",i);
		this.ten=ten;
		l=luong*ngay;
		t=ngay>=25?l/5:ngay>=22?l/10:0;
		p=cv.equals("GD")?250000:cv.equals("PGD")?200000:cv.equals("TP")?180000:150000;
	}
	public long getTong(){
		return l+t+p;
	}
	public String toString(){
		return ma+" "+ten+" "+l+" "+t+" "+p+" "+getTong();
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<NhanVien> a=new ArrayList<NhanVien>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim();
			long l=Long.parseLong(br.readLine().trim()),d=Long.parseLong(br.readLine().trim());
			NhanVien x=new NhanVien(i,t,l,d,br.readLine().trim());
			a.add(x);
		}
		Collections.sort(a,new Comparator<NhanVien>(){
			public int compare(NhanVien x,NhanVien y){
				return Long.compare(y.getTong(),x.getTong());
			}
		});
		StringBuilder o=new StringBuilder();
		for(NhanVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

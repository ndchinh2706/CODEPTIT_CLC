import java.util.*;
import java.io.*;
class SinhVien{
	private String ten;
	private double t;
	private int r;
	public SinhVien(String ten,double t,int r){
		this.ten=ten;
		this.t=t;
		this.r=r;
	}
	public double getT(){
		return t;
	}
	public String kq(double c){
		String x="KHONG";
		if(t>=c){
			if(t>=3.6&&r>=90)
				x="XUATSAC";
			else if(t>=3.2&&r>=80)
				x="GIOI";
			else if(t>=2.5&&r>=70)
				x="KHA";
		}
		return ten+": "+x;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());
		int n=Integer.parseInt(st.nextToken()),m=Integer.parseInt(st.nextToken());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=0;i<n;i++){
			String s=br.readLine().trim();
			st=new StringTokenizer(br.readLine());
			a.add(new SinhVien(s,Double.parseDouble(st.nextToken()),(int)Math.round(Double.parseDouble(st.nextToken()))));
		}
		ArrayList<SinhVien> b=new ArrayList<SinhVien>(a);
		Collections.sort(b,new Comparator<SinhVien>(){
			public int compare(SinhVien x,SinhVien y){
				return Double.compare(y.getT(),x.getT());
			}
		});
		double c=m<=0?5:b.get(Math.min(m,n)-1).getT();
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			o.append(x.kq(c)).append("\n");
		System.out.print(o);
	}
}

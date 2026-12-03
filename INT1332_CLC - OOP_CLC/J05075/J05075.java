import java.util.*;
import java.io.*;
class SinhVien{
	private String ma,ten,lop;
	private int d;
	public SinhVien(String ma,String ten,String lop){
		this.ma=ma;
		this.ten=ten;
		this.lop=lop;
	}
	public String getMa(){
		return ma;
	}
	public String getLop(){
		return lop;
	}
	public void diemDanh(String s){
		d=10;
		for(char c:s.toCharArray())
			d-=c=='v'?2:c=='m'?1:0;
		d=Math.max(d,0);
	}
	public String toString(){
		return ma+" "+ten+" "+lop+" "+d+(d==0?" KDDK":"");
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		HashMap<String,SinhVien> m=new HashMap<String,SinhVien>();
		for(int i=0;i<n;i++){
			SinhVien x=new SinhVien(br.readLine().trim(),br.readLine().trim(),br.readLine().trim());
			a.add(x);
			m.put(x.getMa(),x);
		}
		for(int i=0;i<n;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			m.get(st.nextToken()).diemDanh(st.nextToken());
		}
		String l=br.readLine().trim();
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			if(x.getLop().equals(l))
				o.append(x).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class GiangVien{
	private String ma,ten;
	private double gio;
	public GiangVien(String ma,String ten){
		this.ma=ma;
		this.ten=ten;
	}
	public String getMa(){
		return ma;
	}
	public void them(double g){
		gio+=g;
	}
	public String toString(){
		return ten+" "+String.format(Locale.US,"%.2f",gio);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("MONHOC.in"));
		int n=Integer.parseInt(br.readLine().trim());
		for(int i=0;i<n;i++)
			br.readLine();
		br=new BufferedReader(new FileReader("GIANGVIEN.in"));
		int m=Integer.parseInt(br.readLine().trim());
		ArrayList<GiangVien> a=new ArrayList<GiangVien>();
		HashMap<String,GiangVien> h=new HashMap<String,GiangVien>();
		for(int i=0;i<m;i++){
			String s=br.readLine().trim();
			int k=s.indexOf(' ');
			GiangVien x=new GiangVien(s.substring(0,k),s.substring(k+1).trim());
			a.add(x);
			h.put(x.getMa(),x);
		}
		br=new BufferedReader(new FileReader("GIOCHUAN.in"));
		int q=Integer.parseInt(br.readLine().trim());
		while(q-->0){
			StringTokenizer st=new StringTokenizer(br.readLine());
			GiangVien x=h.get(st.nextToken());
			st.nextToken();
			x.them(Double.parseDouble(st.nextToken()));
		}
		StringBuilder o=new StringBuilder();
		for(GiangVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

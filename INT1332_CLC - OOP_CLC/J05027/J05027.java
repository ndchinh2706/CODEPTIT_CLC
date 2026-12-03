import java.util.*;
import java.io.*;
class GiangVien{
	private String ma,ten,bm;
	public GiangVien(int i,String ten,String bm){
		ma=String.format("GV%02d",i);
		this.ten=ten.trim().replaceAll("\\s+"," ");
		this.bm=vt(bm);
	}
	public static String vt(String s){
		StringBuilder r=new StringBuilder();
		for(String w:s.trim().split("\\s+"))
			r.append(Character.toUpperCase(w.charAt(0)));
		return r.toString();
	}
	public boolean co(String k){
		return ten.toLowerCase().contains(k.toLowerCase());
	}
	public String toString(){
		return ma+" "+ten+" "+bm;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<GiangVien> a=new ArrayList<GiangVien>();
		for(int i=1;i<=n;i++)
			a.add(new GiangVien(i,br.readLine(),br.readLine()));
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			String b=br.readLine().trim();
			o.append("DANH SACH GIANG VIEN THEO TU KHOA ").append(b).append(":\n");
			for(GiangVien x:a)
				if(x.co(b))
					o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

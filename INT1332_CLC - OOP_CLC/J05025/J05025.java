import java.util.*;
import java.io.*;
class GiangVien{
	private String ma,ten,bm;
	public GiangVien(int i,String ten,String bm){
		ma=String.format("GV%02d",i);
		this.ten=ten.trim().replaceAll("\\s+"," ");
		StringBuilder s=new StringBuilder();
		for(String w:bm.trim().split("\\s+"))
			s.append(Character.toUpperCase(w.charAt(0)));
		this.bm=s.toString();
	}
	public String getMa(){
		return ma;
	}
	public String getTen(){
		return ten.substring(ten.lastIndexOf(' ')+1);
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
		Collections.sort(a,new Comparator<GiangVien>(){
			public int compare(GiangVien x,GiangVien y){
				int c=x.getTen().compareTo(y.getTen());
				return c!=0?c:x.getMa().compareTo(y.getMa());
			}
		});
		StringBuilder o=new StringBuilder();
		for(GiangVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

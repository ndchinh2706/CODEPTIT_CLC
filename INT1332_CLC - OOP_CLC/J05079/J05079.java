import java.util.*;
import java.io.*;
class LopHocPhan implements Comparable<LopHocPhan>{
	private String ma,ten,nhom,gv;
	public LopHocPhan(String ma,String ten,String nhom,String gv){
		this.ma=ma;
		this.ten=ten;
		this.nhom=nhom;
		this.gv=gv;
	}
	public String getMa(){
		return ma;
	}
	public String getTen(){
		return ten;
	}
	public int compareTo(LopHocPhan o){
		return Integer.parseInt(nhom)-Integer.parseInt(o.nhom);
	}
	public String toString(){
		return nhom+" "+gv;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<LopHocPhan> a=new ArrayList<LopHocPhan>();
		for(int i=0;i<n;i++)
			a.add(new LopHocPhan(br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		Collections.sort(a);
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			String m=br.readLine().trim();
			String t="";
			for(LopHocPhan x:a)
				if(x.getMa().equals(m))
					t=x.getTen();
			o.append("Danh sach nhom lop mon ").append(t).append(":\n");
			for(LopHocPhan x:a)
				if(x.getMa().equals(m))
					o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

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
	public String getGv(){
		return gv;
	}
	public int compareTo(LopHocPhan o){
		int c=ma.compareTo(o.ma);
		return c!=0?c:Integer.parseInt(nhom)-Integer.parseInt(o.nhom);
	}
	public String toString(){
		return ma+" "+ten+" "+nhom;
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
			String g=br.readLine().trim();
			o.append("Danh sach cho giang vien ").append(g).append(":\n");
			for(LopHocPhan x:a)
				if(x.getGv().equals(g))
					o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

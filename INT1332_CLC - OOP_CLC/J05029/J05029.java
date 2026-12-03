import java.util.*;
import java.io.*;
class DoanhNghiep implements Comparable<DoanhNghiep>{
	private String ma,ten;
	private int sl;
	public DoanhNghiep(String ma,String ten,int sl){
		this.ma=ma;
		this.ten=ten;
		this.sl=sl;
	}
	public int compareTo(DoanhNghiep o){
		return sl!=o.sl?Integer.compare(o.sl,sl):ma.compareTo(o.ma);
	}
	public int getSl(){
		return sl;
	}
	public String toString(){
		return ma+" "+ten+" "+sl;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<DoanhNghiep> a=new ArrayList<DoanhNghiep>();
		for(int i=0;i<n;i++)
			a.add(new DoanhNghiep(br.readLine().trim(),br.readLine().trim(),Integer.parseInt(br.readLine().trim())));
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		int q=Integer.parseInt(br.readLine().trim());
		while(q-->0){
			StringTokenizer st=new StringTokenizer(br.readLine());
			int l=Integer.parseInt(st.nextToken()),r=Integer.parseInt(st.nextToken());
			o.append("DANH SACH DOANH NGHIEP NHAN TU ").append(l).append(" DEN ").append(r).append(" SINH VIEN:\n");
			for(DoanhNghiep x:a)
				if(x.getSl()>=l&&x.getSl()<=r)
					o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

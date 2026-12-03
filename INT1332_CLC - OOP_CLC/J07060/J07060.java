import java.util.*;
import java.io.*;
class CaThi{
	private String ma,ngay,gio,phong,k;
	public CaThi(int i,String ngay,String gio,String phong){
		ma=String.format("C%03d",i);
		this.ngay=ngay;
		this.gio=gio;
		this.phong=phong;
		String[] d=ngay.split("/");
		k=d[2]+d[1]+d[0]+gio;
	}
	public String getMa(){
		return ma;
	}
	public String getK(){
		return k;
	}
	public String toString(){
		return ngay+" "+gio+" "+phong;
	}
}
class LichThi implements Comparable<LichThi>{
	private CaThi c;
	private String mon,nhom,sl;
	public LichThi(CaThi c,String mon,String nhom,String sl){
		this.c=c;
		this.mon=mon;
		this.nhom=nhom;
		this.sl=sl;
	}
	public int compareTo(LichThi o){
		int x=c.getK().compareTo(o.c.getK());
		return x!=0?x:c.getMa().compareTo(o.c.getMa());
	}
	public String toString(){
		return c+" "+mon+" "+nhom+" "+sl;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("MONTHI.in"));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,String> mon=new HashMap<String,String>();
		for(int i=0;i<n;i++){
			String m=br.readLine().trim();
			mon.put(m,br.readLine().trim());
			br.readLine();
		}
		br=new BufferedReader(new FileReader("CATHI.in"));
		int m=Integer.parseInt(br.readLine().trim());
		HashMap<String,CaThi> ca=new HashMap<String,CaThi>();
		for(int i=1;i<=m;i++){
			CaThi x=new CaThi(i,br.readLine().trim(),br.readLine().trim(),br.readLine().trim());
			ca.put(x.getMa(),x);
		}
		br=new BufferedReader(new FileReader("LICHTHI.in"));
		int k=Integer.parseInt(br.readLine().trim());
		ArrayList<LichThi> a=new ArrayList<LichThi>();
		for(int i=0;i<k;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			a.add(new LichThi(ca.get(st.nextToken()),mon.get(st.nextToken()),st.nextToken(),st.nextToken()));
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(LichThi x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

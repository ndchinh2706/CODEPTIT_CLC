import java.util.*;
import java.io.*;
class LoaiSP{
	private String ma,ten;
	private long g1,g2;
	public LoaiSP(String ma,String ten,long g1,long g2){
		this.ma=ma;
		this.ten=ten;
		this.g1=g1;
		this.g2=g2;
	}
	public String getTen(){
		return ten;
	}
	public long gia(char c){
		return c=='1'?g1:g2;
	}
}
class HoaDon{
	private String ma;
	private LoaiSP l;
	private long gg,tt;
	public HoaDon(int i,String m,LoaiSP l,long sl){
		ma=m+"-"+String.format("%03d",i);
		this.l=l;
		long t=sl*l.gia(m.charAt(2));
		gg=t*(sl>=150?50:sl>=100?30:sl>=50?15:0)/100;
		tt=t-gg;
	}
	public long getTt(){
		return tt;
	}
	public String toString(){
		return ma+" "+l.getTen()+" "+gg+" "+tt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,LoaiSP> m=new HashMap<String,LoaiSP>();
		for(int i=0;i<n;i++){
			String a=br.readLine().trim(),b=br.readLine().trim();
			long x=Long.parseLong(br.readLine().trim()),y=Long.parseLong(br.readLine().trim());
			m.put(a,new LoaiSP(a,b,x,y));
		}
		int q=Integer.parseInt(br.readLine().trim());
		ArrayList<HoaDon> a=new ArrayList<HoaDon>();
		for(int i=1;i<=q;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			String s=st.nextToken();
			a.add(new HoaDon(i,s,m.get(s.substring(0,2)),Long.parseLong(st.nextToken())));
		}
		Collections.sort(a,new Comparator<HoaDon>(){
			public int compare(HoaDon x,HoaDon y){
				return Long.compare(y.getTt(),x.getTt());
			}
		});
		StringBuilder o=new StringBuilder();
		for(HoaDon x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

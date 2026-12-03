import java.util.*;
import java.io.*;
class HocSinh{
	private String ma,ten;
	private long tb;
	public HocSinh(int i,String ten,double[] d){
		ma=String.format("HS%02d",i);
		this.ten=ten;
		double s=0;
		for(int k=0;k<10;k++)
			s+=d[k]*(k<2?2:1);
		tb=Math.round(s/12*10);
	}
	public long getTb(){
		return tb;
	}
	public String toString(){
		String x=tb>=90?"XUAT SAC":tb>=80?"GIOI":tb>=70?"KHA":tb>=50?"TB":"YEU";
		return ma+" "+ten+" "+tb/10+"."+tb%10+" "+x;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<HocSinh> a=new ArrayList<HocSinh>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim();
			StringTokenizer st=new StringTokenizer(br.readLine());
			double[] d=new double[10];
			for(int k=0;k<10;k++){
				while(!st.hasMoreTokens())
					st=new StringTokenizer(br.readLine());
				d[k]=Double.parseDouble(st.nextToken());
			}
			a.add(new HocSinh(i,t,d));
		}
		Collections.sort(a,new Comparator<HocSinh>(){
			public int compare(HocSinh x,HocSinh y){
				return Long.compare(y.getTb(),x.getTb());
			}
		});
		StringBuilder o=new StringBuilder();
		for(HocSinh x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

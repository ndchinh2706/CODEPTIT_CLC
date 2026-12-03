import java.util.*;
import java.io.*;
class CuaRo{
	private String ma,ten,dv;
	private int t;
	public CuaRo(String ten,String dv,String tg){
		this.ten=ten;
		this.dv=dv;
		String[] x=tg.split(":");
		t=Integer.parseInt(x[0])*60+Integer.parseInt(x[1])-360;
		ma=f(dv)+f(ten);
	}
	private static String f(String s){
		StringBuilder b=new StringBuilder();
		for(String w:s.trim().split("\\s+"))
			b.append(Character.toUpperCase(w.charAt(0)));
		return b.toString();
	}
	public int getT(){
		return t;
	}
	public String toString(){
		return ma+" "+ten+" "+dv+" "+Math.round(120.0*60/t)+" Km/h";
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<CuaRo> a=new ArrayList<CuaRo>();
		for(int i=0;i<n;i++)
			a.add(new CuaRo(br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		Collections.sort(a,new Comparator<CuaRo>(){
			public int compare(CuaRo x,CuaRo y){
				return x.getT()-y.getT();
			}
		});
		StringBuilder o=new StringBuilder();
		for(CuaRo x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

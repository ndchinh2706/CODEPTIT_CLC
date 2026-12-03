import java.util.*;
import java.io.*;
class Tram{
	private String ma,ten;
	private double mua;
	private int phut;
	public Tram(int i,String ten){
		ma=String.format("T%02d",i);
		this.ten=ten;
	}
	public void them(String a,String b,double x){
		phut+=f(b)-f(a);
		mua+=x;
	}
	private static int f(String s){
		return Integer.parseInt(s.substring(0,2))*60+Integer.parseInt(s.substring(3,5));
	}
	public String toString(){
		return ma+" "+ten+" "+String.format(Locale.US,"%.2f",mua/phut*60);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		LinkedHashMap<String,Tram> m=new LinkedHashMap<String,Tram>();
		for(int i=0;i<n;i++){
			String t=br.readLine().trim(),a=br.readLine().trim(),b=br.readLine().trim();
			double x=Double.parseDouble(br.readLine().trim());
			if(!m.containsKey(t))
				m.put(t,new Tram(m.size()+1,t));
			m.get(t).them(a,b,x);
		}
		StringBuilder o=new StringBuilder();
		for(Tram x:m.values())
			o.append(x).append("\n");
		System.out.print(o);
	}
}

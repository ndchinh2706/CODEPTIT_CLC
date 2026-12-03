import java.util.*;
import java.io.*;
class GameThu{
	private String ma,ten;
	private int t;
	public GameThu(String ma,String ten,String v,String r){
		this.ma=ma;
		this.ten=ten;
		t=f(r)-f(v);
	}
	private static int f(String s){
		return Integer.parseInt(s.substring(0,2))*60+Integer.parseInt(s.substring(3,5));
	}
	public int getT(){
		return t;
	}
	public String toString(){
		return ma+" "+ten+" "+t/60+" gio "+t%60+" phut";
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<GameThu> a=new ArrayList<GameThu>();
		for(int i=0;i<n;i++)
			a.add(new GameThu(br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		Collections.sort(a,new Comparator<GameThu>(){
			public int compare(GameThu x,GameThu y){
				return y.getT()-x.getT();
			}
		});
		StringBuilder o=new StringBuilder();
		for(GameThu x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

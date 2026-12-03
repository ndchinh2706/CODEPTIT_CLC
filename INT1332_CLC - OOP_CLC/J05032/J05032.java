import java.util.*;
import java.io.*;
class Nguoi{
	private String ten,k;
	public Nguoi(String ten,String ns){
		this.ten=ten;
		String[] d=ns.split("/");
		k=d[2]+d[1]+d[0];
	}
	public String getK(){
		return k;
	}
	public String getTen(){
		return ten;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		Nguoi t=null,g=null;
		for(int i=0;i<n;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			Nguoi x=new Nguoi(st.nextToken(),st.nextToken());
			if(t==null||x.getK().compareTo(t.getK())>0)
				t=x;
			if(g==null||x.getK().compareTo(g.getK())<0)
				g=x;
		}
		System.out.println(t.getTen());
		System.out.println(g.getTen());
	}
}

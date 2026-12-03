import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in,"UTF-8"));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t>0){
			String s=br.readLine();
			if(s==null)
				break;
			s=s.trim();
			if(s.isEmpty())
				continue;
			t--;
			String d=s.replaceAll("[^0-9]","");
			char[] c=d.substring(d.length()-5).toCharArray();
			boolean inc=true,eq=true,lp=true;
			for(int i=0;i<5;i++){
				if(i>0&&c[i]<=c[i-1])
					inc=false;
				if(c[i]!=c[0])
					eq=false;
				if(c[i]!='6'&&c[i]!='8')
					lp=false;
			}
			boolean h=c[0]==c[1]&&c[1]==c[2]&&c[3]==c[4];
			o.append(inc||eq||h||lp?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

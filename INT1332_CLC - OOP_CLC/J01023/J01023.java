import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		String p="+-*/";
		while(t-->0){
			StringTokenizer st=new StringTokenizer(br.readLine());
			String u=st.nextToken(),v=st.nextToken(),w=st.nextToken();
			st.nextToken();
			String z=st.nextToken();
			String r=null;
			for(int x=10;x<100&&r==null;x++){
				if(!m(u,x))
					continue;
				for(int y=10;y<100&&r==null;y++){
					if(!m(w,y))
						continue;
					for(int i=0;i<4&&r==null;i++){
						char c=p.charAt(i);
						if(!(v.equals("?")||v.charAt(0)==c))
							continue;
						int s;
						if(c=='+')
							s=x+y;
						else if(c=='-')
							s=x-y;
						else if(c=='*')
							s=x*y;
						else{
							if(y==0||x%y!=0)
								continue;
							s=x/y;
						}
						if(s>=10&&s<100&&m(z,s))
							r=x+" "+c+" "+y+" = "+s;
					}
				}
			}
			o.append(r==null?"WRONG PROBLEM!":r).append("\n");
		}
		System.out.print(o);
	}
	static boolean m(String s,int x){
		String d=""+x;
		if(s.length()!=d.length())
			return false;
		for(int i=0;i<s.length();i++)
			if(s.charAt(i)!='?'&&s.charAt(i)!=d.charAt(i))
				return false;
		return true;
	}
}

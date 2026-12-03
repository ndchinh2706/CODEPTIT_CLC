import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		StringBuilder o=new StringBuilder();
		while(sc.hasNextInt()){
			int n=sc.nextInt();
			String[] s=new String[n];
			for(int i=0;i<n;i++)
				s[i]=sc.next();
			int m=s[0].length(),r=-1;
			for(int k=0;k<m;k++){
				String g=s[0].substring(k)+s[0].substring(0,k);
				int c=0;
				for(int i=0;i<n&&c>=0;i++){
					int d=-1;
					for(int j=0;j<m;j++)
						if((s[i].substring(j)+s[i].substring(0,j)).equals(g)){
							d=j;
							break;
						}
					c=d<0?-1:c+d;
				}
				if(c>=0&&(r<0||c<r))
					r=c;
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

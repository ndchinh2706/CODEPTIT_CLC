import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		int[] dx={1,2,2,1,-1,-2,-2,-1},dy={2,1,-1,-2,-2,-1,1,2};
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=sc.next(),e=sc.next();
			int[][] d=new int[8][8];
			for(int[] r:d)
				Arrays.fill(r,-1);
			int sx=s.charAt(0)-'a',sy=s.charAt(1)-'1',ex=e.charAt(0)-'a',ey=e.charAt(1)-'1';
			ArrayDeque<int[]> q=new ArrayDeque<int[]>();
			d[sx][sy]=0;
			q.add(new int[]{sx,sy});
			while(!q.isEmpty()){
				int[] u=q.poll();
				for(int k=0;k<8;k++){
					int x=u[0]+dx[k],y=u[1]+dy[k];
					if(x>=0&&x<8&&y>=0&&y<8&&d[x][y]<0){
						d[x][y]=d[u[0]][u[1]]+1;
						q.add(new int[]{x,y});
					}
				}
			}
			o.append(d[ex][ey]).append("\n");
		}
		System.out.print(o);
	}
}

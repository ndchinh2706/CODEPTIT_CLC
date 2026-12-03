import java.util.*;
public class Main{
	static class Matrix{
		private int n,m;
		private long[][] a;
		public Matrix(int n,int m){
			this.n=n;
			this.m=m;
			a=new long[n][m];
		}
		public void nextMatrix(Scanner sc){
			for(int i=0;i<n;i++)
				for(int j=0;j<m;j++)
					a[i][j]=sc.nextLong();
		}
		public Matrix trans(){
			Matrix c=new Matrix(m,n);
			for(int i=0;i<n;i++)
				for(int j=0;j<m;j++)
					c.a[j][i]=a[i][j];
			return c;
		}
		public Matrix mul(Matrix b){
			Matrix c=new Matrix(n,b.m);
			for(int i=0;i<n;i++)
				for(int j=0;j<b.m;j++)
					for(int k=0;k<m;k++)
						c.a[i][j]+=a[i][k]*b.a[k][j];
			return c;
		}
		public String toString(){
			StringBuilder s=new StringBuilder();
			for(int i=0;i<n;i++){
				for(int j=0;j<m;j++)
					s.append(a[i][j]).append(j<m-1?" ":"");
				if(i<n-1)
					s.append("\n");
			}
			return s.toString();
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-->0){
			int n = sc.nextInt(), m = sc.nextInt();
			Matrix a = new Matrix(n,m);
			a.nextMatrix(sc);
			Matrix b = a.trans();
			System.out.println(a.mul(b));
		}
	}
}

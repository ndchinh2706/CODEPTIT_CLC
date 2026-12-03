import java.util.*;
public class Main{
	static class Point3D{
		private long x,y,z;
		public Point3D(long x,long y,long z){
			this.x=x;
			this.y=y;
			this.z=z;
		}
		public static boolean check(Point3D a,Point3D b,Point3D c,Point3D d){
			long ux=b.x-a.x,uy=b.y-a.y,uz=b.z-a.z;
			long vx=c.x-a.x,vy=c.y-a.y,vz=c.z-a.z;
			long wx=d.x-a.x,wy=d.y-a.y,wz=d.z-a.z;
			return ux*(vy*wz-vz*wy)-uy*(vx*wz-vz*wx)+uz*(vx*wy-vy*wx)==0;
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-->0){
			Point3D p1 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
			Point3D p2 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
			Point3D p3 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
			Point3D p4 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
			if(Point3D.check(p1,p2,p3,p4)){
				System.out.println("YES");
			} else{
				System.out.println("NO");
			}
		}
	}
}

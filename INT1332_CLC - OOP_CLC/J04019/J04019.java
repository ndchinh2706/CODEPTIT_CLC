import java.util.*;
public class Main{
	static class Point{
		private double x,y;
		public Point(double x,double y){
			this.x=x;
			this.y=y;
		}
		public static Point nextPoint(Scanner sc){
			return new Point(sc.nextDouble(),sc.nextDouble());
		}
		public double distance(Point p){
			return Math.sqrt((x-p.x)*(x-p.x)+(y-p.y)*(y-p.y));
		}
	}
	static class Triangle{
		private double a,b,c,s;
		public Triangle(Point p1,Point p2,Point p3){
			s=(p2.x-p1.x)*(p3.y-p1.y)-(p2.y-p1.y)*(p3.x-p1.x);
			a=p1.distance(p2);
			b=p2.distance(p3);
			c=p3.distance(p1);
		}
		public boolean valid(){
			return Math.abs(s)>1e-9;
		}
		public String getPerimeter(){
			return String.format(Locale.US,"%.3f",a+b+c);
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- >0){
			Triangle a = new Triangle(Point.nextPoint(sc), Point.nextPoint(sc), Point.nextPoint(sc));
			if(!a.valid()){
				System.out.println("INVALID");
			} else{
				System.out.println(a.getPerimeter());
			}
		}
	}
}

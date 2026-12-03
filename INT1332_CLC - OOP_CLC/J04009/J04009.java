import java.util.*;
class Point{
	private double x,y;
	public Point(){
	}
	public Point(double x,double y){
		this.x=x;
		this.y=y;
	}
	public Point(Point p){
		x=p.x;
		y=p.y;
	}
	public double getX(){
		return x;
	}
	public double getY(){
		return y;
	}
	public double distance(Point p){
		return Math.sqrt((x-p.x)*(x-p.x)+(y-p.y)*(y-p.y));
	}
	public static double distance(Point a,Point b){
		return a.distance(b);
	}
	public String toString(){
		return x+" "+y;
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			Point p1=new Point(sc.nextDouble(),sc.nextDouble()),p2=new Point(sc.nextDouble(),sc.nextDouble()),p3=new Point(sc.nextDouble(),sc.nextDouble());
			double a=p1.distance(p2),b=p2.distance(p3),c=p3.distance(p1);
			if(Math.abs((p2.getX()-p1.getX())*(p3.getY()-p1.getY())-(p2.getY()-p1.getY())*(p3.getX()-p1.getX()))<1e-9)
				o.append("INVALID\n");
			else{
				double p=(a+b+c)/2;
				o.append(String.format(Locale.US,"%.2f",Math.sqrt(p*(p-a)*(p-b)*(p-c)))).append("\n");
			}
		}
		System.out.print(o);
	}
}

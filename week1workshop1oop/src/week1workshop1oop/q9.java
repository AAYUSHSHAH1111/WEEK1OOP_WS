package week1workshop1oop;

	import java.util.Scanner;

	public class q9 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the radius: ");
	        double radius = sc.nextDouble();

	        double area = Math.PI * radius * radius;

	        System.out.println("Area of circle = " + area);

	        sc.close();
	    }
	
}

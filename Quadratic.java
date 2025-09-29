import java.util.Scanner;
public class Quadratic {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Quadratic formula ax^2 + bx + c = 0");
        System.out.print("Enter your value for a (Cannot be 0): ");
        int a = in.nextInt();
        System.out.print("Enter your value for b: ");
        int b = in.nextInt();
        System.out.print("Enter your value for c: ");
        int c= in.nextInt();
        if (a == 0) System.out.println("ERROR! CANNOT BE DEVIDED BY ZERO"); 
        else if (Math.pow(b,2)-4*a*c < 0) System.out.println("There is no solution to this quadratic equation");
        else if (Math.pow(b,2)- 4*a*c == 0) {
            double x = (-b)/(2*a);
            System.out.println("There is one solution to this quadratic equation:\nx=" + x);
        }
        else if (Math.pow(b,2)-4*a*c > 0) {
            double x1 = (-b+Math.sqrt(Math.pow(b,2)-4*a*c))/(2*a);
            double x2 = (-b-Math.sqrt(Math.pow(b,2)-4*a*c))/(2*a);
            System.out.println("There are two solutions to this quadratic equation:\nx=" + x1 + "\nx="+x2);
        }
    }
}
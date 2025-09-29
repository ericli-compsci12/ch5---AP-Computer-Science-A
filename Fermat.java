import java.util.Scanner;
public class Fermat {
    public static void main (String[] args) {
        System.out.println("Fermat's Last Therom holds that there are no integers a, b, c, and n such that a^n + b^n = c^n, except when n<=2");
        Scanner in = new Scanner(System.in);
        System.out.print("Assign value to a here: ");
        int a = in.nextInt();
        System.out.print("Assign value to b here: ");
        int b = in.nextInt();
        System.out.print("Assign value to c here: ");
        int c = in.nextInt();
        System.out.print("Assign value to n here: ");
        int n = in.nextInt();
        if ((n>=2) && (Math.pow(a,n)+Math.pow(b,n)==Math.pow(c,n))) 
        System.out.println("Holy smokes, Fermat was wrong!");
        else 
        System.out.println("No, that doesn't work.");
    }
}
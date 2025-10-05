import java.util.Scanner;
public class Triangle {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Please input the length of the first side: ");
        int side1 = in.nextInt();
        System.out.print("Please input the length of the second side: ");
        int side2 = in.nextInt();
        System.out.print("Please input the length of the third side: ");
        int side3 = in.nextInt();
        if (side3 <=0 || side2 <= 0 || side3<=0) System.out.println("Please enter a positive integer for the side length");
        else if ((checkValid(side1,side2,side3))&&(checkValid(side1,side3,side2))&&(checkValid(side3,side2,side1))) System.out.println("It is possible to form a triangle");
        else System.out.println("It is impossible to form a triangle");
    }
    
    public static boolean checkValid(int x, int y, int z) {
        if ((x + y > z) && (x - y < z)) return true;
        else return false;
    }
}
import java.util.Scanner;
public class Q6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side a :");
        double a = sc.nextDouble();
        System.out.print("Enter side b :");
        double b = sc.nextDouble();
        System.out.print("Enter side h :");
        double h = sc.nextDouble();
        double k = h * (a+b)/2;
        System.out.println("Area of a Trapezoid =" + k);
    }
}

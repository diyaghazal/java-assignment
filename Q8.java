import java.util.Scanner;
public class Q8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter side a :");
        double a = sc.nextDouble();
        System.out.println("Enter side b :");
        double b = sc.nextDouble();
        System.out.println("Enter side c :");
        double c = sc.nextDouble();
        double s = (a+b+c)/2;
        System.out.println("s =" +s);
        double area = Math.sqrt(s * (s - a) * (s - b)* (s - c));
        System.out.println("Area of Triangle =" + area);
    }
}

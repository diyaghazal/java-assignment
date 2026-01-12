import java.util.Scanner;
public class Q5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Voltage :");
        double V = sc.nextDouble();
        System.out.println("Enter Current :");
        double I = sc.nextDouble();
        double power = V * I;
        System.out.println("Power(watts) =" + power);
    }

}

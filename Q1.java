import java.util.Scanner;
public class Q1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter obtained marks :");
        double om = sc.nextDouble();
        System.out.println("Enter maximum marks :");
        double mm = sc.nextDouble();
        double percentage = (om / mm) * 100;
        System.out.println("Percentage =" + percentage);
    }
}
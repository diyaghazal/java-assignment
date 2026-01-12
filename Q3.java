import java.util.Scanner;

public class Q3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Original Selling Price :");
        double osp = sc.nextDouble();
        System.out.println("Enter Discount Percentage :");
        double dp = sc.nextDouble();
        double dsp = osp - (osp * dp / 100);
        System.out.println("Discounted Selling Price =" + dsp);


    }
}

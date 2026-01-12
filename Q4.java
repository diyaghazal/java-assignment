import java.util.Scanner;

public class Q4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Discounted Selling Price :");
        double dsp = sc.nextDouble();
        System.out.println("Enter Discounted Percentage :");
        double dp = sc.nextDouble();
        double osp = dsp/(1-dp/100);
        System.out.println("Original Selling Price =" +osp);
    }
}

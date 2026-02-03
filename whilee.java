import java.util.*;

public class whilee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number: ");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;
        while (i <= n) {
            System.out.println();
            sum += i;
            i++;
        }
        System.out.println("sum is " + sum);
    }
}
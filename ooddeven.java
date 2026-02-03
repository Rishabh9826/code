import java.util.*;

class Mythread extends Thread {
    public void run() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("even");
        } else if (num % 2 != 0) {
            System.out.println("odd");
        } else {
            System.out.println("zero");
        }
    }
}

public class ooddeven {
    public static void main(String[]args) {
        Mythread t1 = new Mythread();
        t1.start();
    }
}
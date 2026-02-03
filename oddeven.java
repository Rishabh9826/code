import java.util.*;

class MyThread extends Thread {
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number: ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
    }
}

public class oddeven {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}
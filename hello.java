import java.util.Scanner;
class myThread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("hello");
        }
    }
}
        class myThread1 extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("\nwellcome");
        }
    }
}
public class hello{
    public static void main(String[]args){
        myThread t1 =new myThread();
        myThread1 t2=new myThread1();
        t1.start();
        t2.start();
        }
}
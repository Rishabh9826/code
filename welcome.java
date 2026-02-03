import java.util.*;
class MyThread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.printf("\nHello");
        }

    }
}
class MyThread1 extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.printf("\nWelcome");
        }

    }
}
public class welcome{

    public static void main(String[]args){
        MyThread t1=new MyThread();
        MyThread1 t2=new MyThread1();
        t1.start();
        t2.start();
    }
}
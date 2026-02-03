import java.util.*;
class rectriangle{
    double wi;
    double hi;
    void arearectriangle(){
        double area=wi*hi;
        System.out.println("The area of rectriangle is "+area);
    }
    void perimeter(){
        double perimeter=2*(wi+hi);
        System.out.println("The perimeter of rectriangle is "+perimeter);
    }
}
public class W3Q2 {
    public static void main(String[]args){
    rectriangle rc=new  rectriangle();
    Scanner sc=new Scanner(System.in);


    System.out.println("enter the width ");
    rc.wi=sc.nextDouble();
    System.out.println("enter the lenth");
    rc.hi=sc.nextDouble();
    rc.arearectriangle();
    rc.perimeter();

    }
}
import java.util.*;

class CAR {
    String model;
    int year;
    String color;

    void carinfo() {
        System.out.println("The model is:" + model);
        System.out.println("The year is:" + year);
        System.out.println("The model is:" + color);

    }
}

public class W3Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CAR c1 = new CAR();

        System.out.println("enter a model ");
        c1.model = sc.nextLine();

        System.out.println("Enter the year");
        c1.year = sc.nextInt();
        sc.nextLine();

        System.out.println("enter the colour");
        c1.color = sc.nextLine();
        CAR c2 = new CAR();

        c1.carinfo();

        System.out.println("enter a model2:");
        c2.model = sc.nextLine();

        System.out.println("Enter the year2:");
        c2.year = sc.nextInt();
        sc.nextLine();

        System.out.println("enter the colour2:");
        c2.color = sc.nextLine();

        System.out.println();
        c2.carinfo();
        
    }
}
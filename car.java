import java.util.*;

class Car {
    String model;
    int year;
    String colour;

    void carinfo() {
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Colour: " + colour);
        System.out.println("--------------------------");
    }
}

 class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Car myCar = new Car();

        System.out.print("Enter car model: ");
        myCar.model = sc.nextLine();  // correct method to read a line of text

        System.out.print("Enter year: ");
        myCar.year = sc.nextInt();
        sc.nextLine(); // consume newline left by nextInt()

        System.out.print("Enter colour: ");
        myCar.colour = sc.nextLine();  // again, use nextLine()

        System.out.println("\nCar Information:");
        myCar.carinfo();

        sc.close();
    }
}

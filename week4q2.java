class Vehicle {
    protected int speed;
}

class Car extends Vehicle {
    public void setSpeed(int s) {
        speed = s;
    }

    public void displaySpeed() {
        System.out.println("Car speed = " + speed);
    
}

public class week4q2 {
    public static void main(String[] args) {
        Car c = new Car();
        c.setSpeed(120);
        c.displaySpeed();
    }
}
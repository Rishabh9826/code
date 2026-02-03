import java.util.*;
abstract class vehicle{
    abstract void fuelType();
    abstract void noofwheels();

}
class car extends vehicle{
    void fuelType(){
        int petrol=25;
        int diesel=23;
        System.out.println("petrol : "+petrol);
        System.out.println("disel : "+diesel);

    }
    void noofwheels(){
        int wheels=4;
        System.out.println("wheel : "+wheels);
    }
    
}
class bike extends vehicle{
    void fuelType(){
        int petrol=21;
        System.out.println("petrol : "+petrol);

    }
    void noofwheels(){
        int wheels=2;
        System.out.println("wheel : "+wheels);
    }
    
}
public class ve{
    public static void main(String[] args) {
        vehicle v=new car();
        vehicle v1=new bike();
        v.fuelType();
        v1.fuelType();
        v.noofwheels();
        v1.noofwheels();
    }
}
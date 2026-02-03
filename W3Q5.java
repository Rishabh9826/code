import java.util.*;
class Person{
    String name;
    int age;
    String address;
void Personinfo(){
    System.out.println("Name is:"+name);
    System.out.println("age is:"+age);
    System.out.println("address:"+address);
}

}

public class W3Q5 {
public static void main (String[]args){
Scanner sc=new Scanner(System.in);
Person p=new Person();
System.out.println("enter your name");
p.name=sc.nextLine();
System.out.println("enter your age");
p.age=sc.nextInt();
System.out.println("enter your address");
p.address=sc.nextLine();
p.Personinfo();
}    
}

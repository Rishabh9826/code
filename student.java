import java.util.*;
class studen {
    String name;
    int id;
}
class students extends studen{
    void takeinfo(){
    Scanner sc =new Scanner(System.in);
    System.out.printf("enter the name : ");
    name=sc.nextLine();
    System.out.printf("Enter the id : ");
    id=sc.nextInt();

    }
    void getinfo(){
        System.out.println("name is :" + name);
        System.out.println("id is : "+ id);
    
}
} 
public class student{
    public static void main(String[]args){
    students s=new students();
    s.takeinfo();
    s.getinfo();
}
}
import java.util.*;
 class Student {
String name;
int rollnumber;
int marks[]=new int[4] ;
 void getinfo(){
    System.out.println("student is "+name);
    System.out.println("rollnumber is "+rollnumber );
    
 }

void grade(){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the marks ");
    for(int i=0; i<4; i++){
        System.out.println("enter the marks "+i);
        marks[i]=sc.nextInt();
    }
    int add=0;
    for(int i=0; i<4; i++){
       add+=marks[i];
       
    }
    double avg=add/ 4.0;
    System.out.println("the grade is "+avg);
}
}
public class W3Q3 {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    Student s1=new Student();
    System.out.println("enter the student name");
    s1.name=sc.nextLine();
    System.out.println("enter the name rollnumber");
    s1.rollnumber=sc.nextInt();
    System.err.println();
    s1.grade();
    System.out.println();
    s1.getinfo();

 }   
}
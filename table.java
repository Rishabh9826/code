import java.util.*;
public class table{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to the table of that number : ");
        int num = sc.nextInt();
        for (int i=1;i<11;i++){
            System.out.println(num + " x " + i + "=" +num+i);
        }
    }
}
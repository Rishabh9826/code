import java.util.*;
public class factorial{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter the number for find factorial : ");
        int num = sc.nextInt();
        int answer=1;
        for (int i=1;i<=num;i++){
            answer*=i;
          }
          System.out.println("the factorial of " + num + " is " + answer);

        }
    }

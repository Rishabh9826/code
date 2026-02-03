import java.util.*;
public class even {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of see even : ");
        int num = sc.nextInt();
        for(int i=1; i<=num;i++){
            if (i%2==0){
                System.out.println(+i+ "is even number ");
            }
        }
    }
    
}

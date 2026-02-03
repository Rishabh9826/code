import java.util.*;
public class array1 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of  array : ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size ;i++){
            System.out.println("enter the element : ");
            arr [i]=sc.nextInt();
        }
        System.out.println("enter the x : ");
        int x=sc.nextInt();
     
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                System.out.println("the index is : "+i);
        }
    }

   }
 }

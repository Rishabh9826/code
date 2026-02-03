import java.util.Scanner;
public class matrix{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int number1[][]=new int[3][3];
        int number2[][]=new int[3][3];
System.out.println("enetr matrix 1");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                number1[i][j]=sc.nextInt();
            }
            System.out.println("\n");
        }
        System.out.println("enetr matrix 2");
             for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                number2[i][j]=sc.nextInt();
            }
            System.out.println("\n");
        }
          int answer[][]=new int[3][3];
         for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
               answer[i][j] =number1[i][j]* number2[i][j];
            }
        }
        System.out.println("answer");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
              System.out.println(+answer[i][j]); 
              System.out.println("\t");
    
            }
            
            System.out.println("\n");
        }
       
    
}}
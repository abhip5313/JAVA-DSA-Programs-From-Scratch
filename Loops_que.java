import java.util.Scanner;

public class Loops_que {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // int n = sc.nextInt();

        // int sum = 0;

        // for( int i = 0; i <= n; i++){
        //     sum = sum + i;
        // }
        // System.out.println(sum); 

        // int n = sc.nextInt();

        // for(int i=1;i<10;i++){
        //     System.out.println(n + " * " + i + " = " + n*i);
        // }


        //Home Work
        // for(int i=0;i<3;i++){
        //     System.out.println("Hello");
        // }

        //Home Work 2

        // int n = sc.nextInt();

        // for(int i=0;i<=n;i++){
        //     if(i%2==0){
        //         System.out.println(i);
        //     }
        // }

        //  int choice;

        // do {
        //     System.out.println("Enter 0 or 1");
        //     choice = sc.nextInt();

        //     if (choice == 1) {

        //         System.out.println("Enter the Marks of Student");
        //         int marks = sc.nextInt();

        //         if (marks >= 90 && marks <= 100) {
        //             System.out.println("This is Good");
        //         }
        //         else if (marks >= 60 && marks <= 89) {
        //             System.out.println("This is also Good");
        //         }
        //         else if (marks >= 0 && marks <= 59) {
        //             System.out.println("This is good as well");
        //         }
        //         else {
        //             System.out.println("Invalid Marks");
        //         }
        //     }
        //     else if (choice == 0) {
        //         System.out.println("Program is Terminated");
        //     }
        //     else {
        //         System.out.println("Enter only 0 or 1");
        //     }

        // } while (choice != 0);

        // sc.close();



        int a = sc.nextInt();

        if(a%2==1){
            System.out.println(a + " is Prime Number");
        }
        else{
            System.out.println(a + " is Not Prime Number");
        }
    }
}
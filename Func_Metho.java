import java.util.*;

public class Func_Metho {

//     public static void printMyName(String name){
//         System.out.print(name);
//         return ;
//     }

        // public static int calculateSum(int a, int b){
        //     int sum = a+b;
        //     return sum;
        // }


        // public static int calculateProduct(int a, int b){
        //     return a*b ;
        // }

        // public static void printFactorial(int n ){

        //     int factorial = 1;

        //     for (int i=n;i>=1;i--){
        //         factorial = factorial * i;
        //     }
        //     System.out.println(factorial);
        //     return;
        // }


        public static void checkEven(int n){
            if(n%2==0){
                System.out.println("It is even number");
            }
            else {
                System.out.println("It is not even number");
            }
        }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // String name = sc.next();

        // printMyName(name);

        // 2nd function call

        // int a = sc.nextInt();

        // int b = sc.nextInt();

        // int sum = calculateSum(a, b);

        // System.out.println("Sum of two numbers is: " + sum);

        
        // 3rd Function 

        // System.out.println("The Product of two valus is : " + calculateProduct(a, b));

        int n = sc.nextInt();

        // printFactorial(n);


        // 4th function

        checkEven(n);
    }
}


// Functions

// Syntax 

// public static return_type functiona_name(type1 args, type2 args){
// operation
//}

// return types example :
// int, float, string, void (no return empty)
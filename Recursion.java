import java.util.Scanner;

public class Recursion {

    // Print no 5 to 1 using recursion

    // Recursion :  Function call itself until base condition not satisfied

    // public static void printNumb(int n){
    //     if(n==0){
    //         return;
    //     }
    //     System.out.println(n);
    //     printNumb(n-1);

    // }

     // print no 1 to 5

    // public static void printno(int n){
    //     if(n==6){
    //         return;
    //     }
        
    //     System.out.println(n);
    //     printno(n+1);
    // }

    // Sum of n natural numbers

    // public static void printSum(int i, int n, int sum){
        
    //     if(i == n){
    //     sum += i;
    //     System.out.println(sum);
    //     return;
    //     }

    //     sum += i;
    //     printSum(i+1, n, sum);
    // }

    // Print Factorial of n numbers

    // public static int calcFactorial(int n) {
    //     if(n == 1 || n == 0){
    //         return 1;

    //     }

    //     int fac_nm1 = calcFactorial(n-1);
    //     int fac_n = n * fac_nm1;
    //     System.out.println(fac_n);
    //     return fac_n;
    // }

    // Fibonacci Series till n th term

    // public static void fibonacci_series(int a, int b, int n) {
    //     if( n ==0){
    //         return;
    //     }
    //     int c = a +b;
    //     System.out.println(c);
    //     fibonacci_series(b, c, n-1);
        
    // }

    // x^n 

    public static int calPower(int x, int n){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }

        int xPownm1 = calPower(x, n-1);
        int xPown = x * xPownm1;
        return xPown;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt(); // Input get from userclear
        // printNumb(n);
        // printno(n);
        // printSum(1, 6, 0);
        // calcFactorial(n);


        int a = 0, b =1;
        // fibonacci_series(a, b, n-1 );

        int x=2, n=5;
        int ans = calPower(x, n);
        System.out.println(ans);
    }
}

import java.util.*;

public class Calculator_Conditional_Statements {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        switch(sc.nextInt()){
            case 1:
                System.out.println("Sum of a and b is: " + (a+b));
                break;
            case 2:
                System.out.println("Subtraction of a and b is: " + (a-b));
                break;
            case 3:
                System.out.println("Multiplication of a and b is: " + (a*b));
                break;
            case 4:
                System.out.println("Division of a and b is: " + (a/b));
                break;
            default:
                System.out.println("Invalid Input");
        }
    }
}

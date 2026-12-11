// if-else, else-if, switch, break
import java.util.*;

public class Conditional_Statements {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // int age = sc.nextInt();
        
        // if(age>18){
        //     System.out.println("You are Adult");
        // }
        // else{
        //     System.out.println("You are not Adult");
        // }

// Check Even or odd number

        // int x = sc.nextInt();

        // if(x%2==0){
        //     System.out.println("Even Number");
        // }
        // else{
        //     System.out.println("Odd Number");
        // }

        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // if (a==b){
        //     System.out.println("Both numbers are equal");
        // }
        // else if(a>b){
        //     System.out.println("A is greater");
        // }
        // else{
        //     System.out.println("B is greater");
        // }
// else if
        String button = sc.nextLine();

        // if (button==1){
        //     System.out.println("Hello");
        // }
        // else if(button==2){
        //     System.out.println("Namaste");
        // }
        // else if(button==3){
        //     System.out.println("Bonjour");
        // }
        // else{
        //     System.out.println("Invalid Button");
        // }

// switch case
        switch(button){
            case "a":
                System.out.println("Hello");
                break;
            case "b":
                System.out.println("Namaste");
                break;
            case "c":
                System.out.println("Bonjour");
                break;
            default:
                System.out.println("Invalid Button");
        }

    }   
}


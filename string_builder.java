import java.util.*;

public class string_builder {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        
        // String Builder Declaration

        // StringBuilder sb = new StringBuilder("hello");

        // charAt Function in SB

        // System.out.println(sb.charAt(0));

        // setCharAt Function in SB

        // sb.setCharAt(0, 'P');

        // System.out.println(sb);


        // insert Function

        // sb.insert(6, 'A');

        // System.out.println(sb);


        // Delete the char

        // sb.delete(6,7);

        // System.out.println(sb);

        // append = > add char in end of string

        // sb.append('e');
        // sb.append('l');
        // sb.append('l');
        // sb.append('o');


        // lenght od sb 


        // System.out.println(sb);


        // Reverse String Function

        // for (int i=0; i<sb.length()/2;i++){

        //     int front = i;
        //     int back = sb.length() - 1 - i;
            
        //     char frontchar = sb.charAt(front);
        //     char backchar = sb.charAt(back);

        //     sb.setCharAt(front, backchar);
        //     sb.setCharAt(back, frontchar);
        // }

        // System.out.println(sb);


        // Practice QUe
        System.out.print("Enter Your Email Address : ");
        StringBuilder email = new StringBuilder(sc.next());

        String username = "";

        // for (int i=0;i<email.length();i++){
        //     if(email.charAt(i) == '@'){
        //         break;
        //     }
        //     else{
        //         username += email.charAt(i);
        //     }
        // }
        // System.out.println(username);


        //  2nd method to solve this problem Simple logic
        

        int index = email.indexOf("@");

        email.delete(index, email.length());

        System.out.println(email);




    }
}

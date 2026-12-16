import java.util.Scanner;

public class Bit_Manipulation {
    public static void main(String[] args) {
        // 4 Operation : Get Bit, Set Bit, clear bit , Update bit

        // Get Bit

        Scanner sc = new Scanner(System.in);

        // int n = sc.nextInt();
        // int pos = 2;
        // int BitMask = 1<<pos;

        // if((BitMask & n) == 0){
        //     System.out.println("The bit was zero");
        // }
        //  else {
        //     System.out.println("Bit was one");
        //  }

        // Set Bit

        // int n = 5;

        // int pos = 1;

        // int BitMask = 1<<pos;

        // int newno = BitMask | n;
        // System.out.println(newno);

        // clear Bit

        // int pos = 2 ;
        // int BitMask = 1<<pos;

        // int newBitMask = ~(BitMask);

        // int newno = newBitMask & n;
        // System.out.println(newno);

        // Update (when you make 0 then perform clear bit operation | When you make 1 then perform set bit operation )

        int n =5;

        int pos = 1;

        int oper = sc.nextInt();

        int bitmask = 1<<pos;
        if( oper == 1){
            int newNumber = bitmask |n;
            System.out.println(newNumber);
        }
        else {
            int newBitMsk = ~(bitmask);
            int newNumber = newBitMsk & n;
            System.out.println(newNumber);
        }

    }
}

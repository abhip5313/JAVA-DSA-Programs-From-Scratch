public class Recursion_Problems {

    // 1. Tower of Hanoi

    // public static void towerOfHanoi(int n, String src, String helper , String Dest){
    //     if(n == 1){
    //         System.out.println("Transfer disk " + n + " from " + src + " to " + Dest);
    //         return ;
    //     }
    //     towerOfHanoi(n-1, src, Dest, helper);
    //     System.out.println("Transfer disk " + n + " from " + src + " " + Dest);
    //     towerOfHanoi(n-1, helper, src, Dest);
    // }

    // Reverse STring using recursion

    // public static void printRev(String str, int idx){
    //     if(idx == 0){
    //         System.out.println(str.charAt(idx)); 
    //         return;
    //     }

    //     System.out.print(str.charAt(idx));
    //     printRev(str, idx-1);
    // }

    // Find duplicate in String

    public static boolean [] map = new boolean[26];

    public static void findDuplicates(String str, int idx, String newString){

        if(idx == str.length()){
            System.out.println(newString);
            return;
        }

        char currChar = str.charAt(idx);
        if(map[currChar - 'a']){
            findDuplicates(str, idx +1, newString);
        }
        else {
            newString += currChar;
            map[currChar - 'a'] = true;
            findDuplicates(str, idx +1, newString);
            }
        }

    public static void main(String[] args) {
        // 9 best recursion problems

        // int n = 2;

        // towerOfHanoi(n,"S", "H","D");


        // String str = "abcd";
        // printRev(str,str.length()-1);


        String str = "aabdcjfbjhjehg";
        findDuplicates(str,0,"");    




    }
}

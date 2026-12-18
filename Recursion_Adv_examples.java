public class Recursion_Adv_examples {


    // Permutation of String
    // find all Possible combinations

    // public static void permString(String str, String permutation){

    //     if(str.length() == 0){
    //         System.out.println(permutation);
    //         return;
    //     }

    //     for(int i=0;i<str.length();i++){
    //         char currChar = str.charAt(i);
    //          String newString = str.substring(0,i) + str.substring(i+1);
    //          permString(newString, permutation+currChar);
    //     }
    // }


    // Calculate Total Paths

    // public static int findPaths(int i, int j, int n, int m){

    //     if(i == n || j == m){
    //         return 0;
    //     }
    //     if (i == n-1 && j == m-1) {
    //         return 1;
    //     }

    //     int downPaths = findPaths(i+1, j, n, m);
    //     int rightPaths = findPaths(i, j+1, n, m);

    //     return downPaths + rightPaths;
    //    }

    // Tiles Placement on floor

        // public static int placeTiles(int n, int m){
        //     if(n == m){
        //         return 2;
        //     }
        //     if(n < m){
        //         return 1;
        //     }

        //     int verTiles = placeTiles(n-m, m);

        //     int horTiles = placeTiles(n-1, m);

        //     return verTiles + horTiles;
        // }


        // find Ways to invite guest

        public static int inviteGuest(int n){
            if(n <= 1){
                return 1;
            }
            int single = inviteGuest(n-1);

            int pair = (n-1) * inviteGuest(n-2);

            return single + pair ;
        }


    public static void main(String[] args) {

        // 1st que Function call

        // String str = "abc";
        // permString(str, "");

        // 2nd que function call

        // int n = 3, m = 3;
        // int totalPaths = findPaths(0, 0, n, m);
        // System.out.println("TotalPaths : " + totalPaths);

        // 3rd que function call

        // int n = 4,m = 2;
        // System.out.println(placeTiles(n, m));

        int n = 4;
        int total_ways = inviteGuest(n);
        System.out.println(total_ways);

        

    }
}

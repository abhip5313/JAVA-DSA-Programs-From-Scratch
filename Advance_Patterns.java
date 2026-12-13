public class Advance_Patterns {
    public static void main(String[] args){
    //    int  n = 4;

    // First Pattern

    //    for(int i=1;i<=n;i++){
    //         for (int j=1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         // Spaces

    //         int spaces = 2*(n-i);
    //         for (int j=1;j<=spaces;j++){
    //             System.out.print(" ");
    //         }
    //         for (int j=1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //    }

    //    for(int i=n;i>=1;i--){
    //         for (int j=1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         // Spaces

    //         int spaces = 2*(n-i);
    //         for (int j=1;j<=spaces;j++){
    //             System.out.print(" ");
    //         }
    //         for (int j=1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //    }


    // Second Pattern

        // for (int i=1;i<=n;i++){
        //     for (int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }
        //     for (int j=1;j<=5;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }


        // Third Pattern
        // int number = 1;
        // for (int i=1;i<=n;i++){

        //     for (int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }
        //     for(int j=1;j<=i;j++){
        //         System.out.print("" + number + " ");
        //         number++;
        //     }
        //     System.out.println();
        // }

        // Fourth Pattern

        int n = 5;


        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }

            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }

    }
}

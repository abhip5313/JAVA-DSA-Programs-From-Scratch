import java.util.Scanner;

public class patterns {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);

        int n = 4;

        int m = sc.nextInt();

        // int m = 5;

        // First Pattern

        // for (int i=1;i<=n;i++){
        //     for(int j=1;j<=m;j++){
        //     System.out.print("*");
        //     }
        //     System.out.println();
        // }


        // Second Pattern


        // for (int i=1;i<=n;i++){
        //     for(int j=1;j<=m;j++){
        //         if(i==1 || i==n || j==1 || j==m){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }

        //     }
        //     System.out.println();
        // }


        // Third Pattern

        // for (int i=n;i>=1;i--){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.err.println("");
        // }

        // Fourth Pattern

        // for (int i=1;i<=n;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.err.println("");
        // }

        // for (int i=1;i<=n;i++){
        //     for(int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }
        //     for (int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }


        // Fifth Pattern


        // for(int i=1;i<=m;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }


        // Sixth Pattern


        // for(int i=1;i<=m;i++){
        //     for(int j=1;j<=m-i+1;j++){
        //         System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }

        // Seventh Pattern

        // int number =1;

        // for(int i=1;i<=m;i++){
        //     for (int j=1;j<=i;j++){
        //         System.out.print(number + " ");
        //         number++;
        //     }
        //     System.out.println();
        // }

        // Eighth Pattern

        for (int i=1;i<=m;i++){
            for(int j=1;j<=i;j++){
                int sum = i+j;
                if(sum%2==0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }

            }
            System.out.println();
        }

    }
}

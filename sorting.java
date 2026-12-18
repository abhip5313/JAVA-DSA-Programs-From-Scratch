public class sorting {

    public static void sortArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Bubble Sort, Selection Sort, Insertion Sort

        int arr[] = {8,98,0,-1,7,3,2,1};

        // Bubble sort

        // for (int i=0;i<arr.length-1;i++){
        //     for(int j=0; j<arr.length-i-1; j++){
        //         if(arr[j] > arr[j+1]){
        //             int temp = arr[j];
        //             arr [j] = arr[j+1];
        //             arr[j+1] = temp;
        //         }
        //     }
        // }


        // Selection sort

        // for (int i=0;i<arr.length-1;i++){
        //     int smallest = i;

        //     for(int j=i+1;j<arr.length;j++){
        //         if ( arr[smallest] > arr[j]){
        //         smallest = j;
        //         }
        //     }
        //     int temp = arr[smallest];
        //     arr[smallest] = arr[i];
        //     arr[i] = temp;
        // }


        // Insertion Sort

            for(int i=0;i<arr.length;i++){
                int current = arr[i];
                int j = i-1;

                while(j>=0 && current < arr[j]){
                    arr[j+1] = arr[j];
                    j--;
               }

               arr[j+1] = current;
            }
        sortArray(arr);
    }
}

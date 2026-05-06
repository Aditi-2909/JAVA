//bubble sort

public class bubblesort1 {
    public static void printArray(int arr[]) {
        for(int i =0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        
    }
    public static void main(String[] args) {
        int arr[] = {67,4,9,24,12,8};

        //outer loop
        for(int i = 0; i < arr.length-1;i++){
        //inner loop
        for(int j = 0;j < arr.length-i-1;j++){
            if(arr [j] > arr[j+1] ){
                int temp = arr[j];
                 arr[j] = arr[j+1];
                 arr[j+1] =temp;
            }
        }
        }
      printArray(arr);
    }
    
}

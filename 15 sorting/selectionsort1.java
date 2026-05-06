public class selectionsort1 {
    public static void calculateArray(int arr[]) {
        for(int i =0;i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        
    }
    public static void main(String[] args) {
        int arr[] = {7,5,75,43,12};

        for(int i = 0;i < arr.length;i++){
            int smallest = i;
            for(int j =0; j < arr.length-1;j++){
                if(arr[smallest]> arr[j+1]){
                   smallest =j; 
                }

            }
            int temp = arr [smallest];
           arr [smallest]= arr[i];
            arr[i] =temp;

        }
        calculateArray(arr);
    }
    
}

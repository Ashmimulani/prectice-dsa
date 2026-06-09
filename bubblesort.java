public class bubblesort{
    public static void Bubblesort(int[]arr){
        int n = arr.length;
        for(int i = n-1;i>=1;i--){
            for(int j = 0;j<i;j++){
                if(arr[j]>arr[j+1]){
                     int temp = arr[j];
                     arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
           
        }
        System.out.print("After sorting:");
        for(int num : arr){
            System.out.print(num + " ");
        }
    }
        public static void main(String[] args){
            int[] arr = {25,36,27,8,937,72,8,36,6};
            System.out.print("Before sorting:");
            for(int num : arr){
                System.out.print(num + " ");
            }
            Bubblesort(arr);
    }
}
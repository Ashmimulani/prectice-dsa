public class Checksortarr{
    public static void main(String[] args){
        int[] arr = {32,3,56,47,38,28,2};
        int n = arr.length;
        boolean sorted = true;
        for(int i = 0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                sorted = false;
            }
        }
        if(sorted)
        System.out.println("Array is sorted");
        else
            System.out.println("Array is not sorted");
                    
    }
}
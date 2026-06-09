public class selectionsort{
public static void Selectionsort(int[]arr){
    int n = arr.length;
    for(int i =0;i<n-1;i++){
        int minIndex = i;
    for(int j=i+1;j<n;j++){
            if(arr[j]<arr[minIndex]){
                minIndex=j;
            }
        }
        int temp = arr[minIndex];
        arr[minIndex] = arr[i];
        arr[i] = temp;
    }
    System.out.println("After sorting:");
    for(int num :arr){
        System.out.print(num + " ");
    }
}
public static void main(String[] args){
    int[] arr = {12,34,2,46,72,34,2,9};
    System.out.println("Before sorting:");
    for(int num : arr){
        System.out.print(num + " ");
    }
    Selectionsort(arr);
}
}
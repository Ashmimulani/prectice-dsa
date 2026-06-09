public class Secondlargest{
    public static void main(String[] args){
        int [] arr = {23,45,46,2,64,82,6};
        int n = arr.length;
        for(int i = n-1;i>1;i--){
            for(int j = 0;j<i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("Second largest " +arr[n-2]);

    }
}
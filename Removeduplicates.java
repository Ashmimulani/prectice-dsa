public class Removeduplicates {

    public static int removeduplicates(int[] arr) {

        int n = arr.length;

        int i = 0;

        for (int j = 1; j < n; j++) {

            if (arr[i] != arr[j]) {
                arr[i + 1] = arr[j];
                i++;
            }
        }

        return i + 1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 2, 3, 3, 4, 5, 5};

        int length = removeduplicates(arr);

        System.out.println("array after removing duplicates:");

        for (int i = 0; i < length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
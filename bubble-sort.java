import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {7, 3, 5, 1, 9};

        System.out.println("Before sorting: " + Arrays.toString(arr));

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("After the sorting: " + Arrays.toString(arr));
    }
}
import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {

        int[] arr = {8, 3, 6, 1, 9};

        Arrays.sort(arr);

        System.out.println("Sorted Array:");

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

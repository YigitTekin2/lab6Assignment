import java.util.Random;
import java.util.Arrays;

public class Scenario2 {

    public static void main(String[] args) {
        Random rand = new Random();
        int size = rand.nextInt(11) + 10;
        int[] arr = new int[size];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100);
        }

        System.out.println("Original array: " + Arrays.toString(arr));

        int[] rotated = rotateRight(arr);

        System.out.println("Rotated array:  " + Arrays.toString(rotated));
    }

    public static int[] rotateRight(int[] arr) {
        int[] rotated = new int[arr.length];
        rotated[0] = arr[arr.length - 1];
        for (int i = 1; i < arr.length; i++) {
            rotated[i] = arr[i - 1];
        }
        return rotated;
    }
}


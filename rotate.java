
import java.util.*;

public class rotate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int[] temp = new int[arr.length];

        
        int k = 2;

        for (int i = 0; i < k; i++) {
            int last = arr[arr.length - 1];
            temp[0] = last;

            for (int j = 1; j < arr.length; j++) {
                temp[j] = arr[j - 1];
            }
            for (int j = 0; j < arr.length; j++) {
                arr[j] = temp[j];
}
        }

        System.out.println(Arrays.toString(temp));
    }
}

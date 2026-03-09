package two_pointers;

import java.util.Arrays;
import java.util.HashMap;

/**
 * finding_pair_of_elements using hashmap
 *
 * @author arund
 * Date: 3/7/26
 * Time: 9:02 PM
 */
public class finding_pair_of_elements {
    public static void main(String[] args) {
        int[] arr = {10,20,35,50,75,80};
        int sum = 110;
        System.out.println(Arrays.toString(isPairSum(arr, sum)));
    }

    private static int[] isPairSum(int[] arr, int sum) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int j = 0; j < arr.length; j++) {
            int diff = sum - arr[j];
            if (map.containsKey(diff)) {
                return new int[]{arr[map.get(diff)], arr[j]};
            }

            map.put(arr[j], j);
        }
        return new int[0];
    }
}

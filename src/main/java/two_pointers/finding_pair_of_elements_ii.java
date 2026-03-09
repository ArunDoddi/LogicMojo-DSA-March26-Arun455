package two_pointers;

import java.util.Arrays;
import java.util.HashMap;

/**
 * finding_pair_of_elements_ii using two pointers
 *
 * @author arund
 * Date: 3/7/26
 * Time: 9:21 PM
 */

public class finding_pair_of_elements_ii {
    public static void main(String[] args) {
        int[] arr = {10,20,35,50,75,80};
        int sum = 110;
        System.out.println(isPairSum(arr, sum));
    }

    private static boolean isPairSum(int[] arr, int sum) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            if (arr[i] + arr[j] == sum) {
                return true;
            }else if (arr[i] + arr[j] < sum) {
                i++;
            }else{
                j--;
            }
        }
        return false;
    }
}

